const express = require('express');
const router = express.Router();
const { songs, users } = require('../database');
const { Trie, SongMap } = require('../utils/dsa');

// Initialize DSA structures for songs
const songMap = new SongMap(songs);
const trie = new Trie();
songs.forEach(s => {
    trie.insert(s.title, s.id);
    trie.insert(s.artist, s.id);
});

router.get('/', (req, res) => {
    res.json(songs);
});

router.get('/search', (req, res) => {
    const { q } = req.query;
    if (!q) return res.json([]);
    const songIds = trie.search(q);
    const results = songIds.map(id => songMap.getSong(id));
    res.json(results);
});

router.get('/filter', (req, res) => {
    const { mood } = req.query;
    if (!mood) return res.json(songs);
    const filtered = songs.filter(s => s.mood.toLowerCase() === mood.toLowerCase());
    res.json(filtered);
});

router.post('/like/:id', (req, res) => {
    const songId = parseInt(req.params.id);
    const { userId } = req.body; // In a real app, get from JWT middleware
    const user = users.find(u => u.id === userId);
    const song = songMap.getSong(songId);

    if (!user || !song) return res.status(404).json({ message: "User or Song not found" });

    if (!user.likedSongs.includes(songId)) {
        user.likedSongs.push(songId);
        // Update Taste DNA
        song.genres.forEach(g => {
            user.tasteDNA[g] = (user.tasteDNA[g] || 0) + 1;
        });
    } else {
        // Unlike logic
        user.likedSongs = user.likedSongs.filter(id => id !== songId);
        song.genres.forEach(g => {
            user.tasteDNA[g] = Math.max(0, (user.tasteDNA[g] || 0) - 1);
        });
    }

    res.json({ likedSongs: user.likedSongs, tasteDNA: user.tasteDNA });
});

module.exports = router;
