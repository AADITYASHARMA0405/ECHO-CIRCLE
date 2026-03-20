const express = require('express');
const router = express.Router();
const { songs, users } = require('../database');
const { MusicGraph, MaxHeap, calculateManhattanDistance, SongMap } = require('../utils/dsa');

const songMap = new SongMap(songs);
const musicGraph = new MusicGraph();

// Initialize Graph with relationships (demo: songs from same artist/genre are connected)
songs.forEach(s => musicGraph.addSong(s.id));
for (let i = 0; i < songs.length; i++) {
    for (let j = i + 1; j < songs.length; j++) {
        const s1 = songs[i];
        const s2 = songs[j];
        const sharedGenre = s1.genres.some(g => s2.genres.includes(g));
        const sameArtist = s1.artist === s2.artist;
        if (sharedGenre || sameArtist) {
            musicGraph.addEdge(s1.id, s2.id);
        }
    }
}

router.post('/for-you', (req, res) => {
    const { userId } = req.body;
    const user = users.find(u => u.id === userId);
    if (!user) return res.status(404).json({ message: "User not found" });

    const maxHeap = new MaxHeap();

    // 1. BFS Recommendations from liked songs
    const bfsRecommendations = new Set();
    user.likedSongs.forEach(songId => {
        const nearby = musicGraph.bfs(songId, 2);
        nearby.forEach(id => bfsRecommendations.add(id));
    });

    // 2. Score ALL songs based on Taste DNA + BFS relevance
    songs.forEach(song => {
        if (user.likedSongs.includes(song.id)) return; // Don't recommend already liked songs

        let score = 0;
        // Taste DNA Match (Genre overlap weights)
        song.genres.forEach(g => {
            score += (user.tasteDNA[g] || 0) * 10;
        });

        // BFS Relevance Bonus
        if (bfsRecommendations.has(song.id)) {
            score += 50;
        }

        maxHeap.insert({ score, data: song });
    });

    const recommendations = maxHeap.extractTopK(10);
    res.json(recommendations);
});

router.get('/taste-dna', (req, res) => {
    const { userId } = req.query;
    const user = users.find(u => u.id === parseInt(userId));
    if (!user) return res.status(404).json({ message: "User not found" });

    // Calculate "Tagline" based on highest genre
    let maxGenre = 'pop';
    let maxVal = -1;
    for (let g in user.tasteDNA) {
        if (user.tasteDNA[g] > maxVal) {
            maxVal = user.tasteDNA[g];
            maxGenre = g;
        }
    }

    const taglines = {
        pop: "The Chart Topper",
        rock: "The Rebel Soul",
        'hip-hop': "The Rhythm Master",
        electronic: "The Synth Wizard",
        'lo-fi': "The Chill Vibe Hunter",
        classical: "The Virtuoso",
        jazz: "The Smooth Operator"
    };

    res.json({
        dna: user.tasteDNA,
        tagline: taglines[maxGenre] || "The Music Enthusiast"
    });
});

module.exports = router;
