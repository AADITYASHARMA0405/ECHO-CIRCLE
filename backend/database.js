const genres = ['pop', 'rock', 'hip-hop', 'electronic', 'lo-fi', 'classical', 'jazz'];
const moods = ['Happy', 'Chill', 'Hype', 'Sad', 'Focus'];

const songs = [
    { id: 1, title: "Blinding Lights", artist: "The Weeknd", genres: ["pop"], mood: "Happy", tempo: "high" },
    { id: 2, title: "Starboy", artist: "The Weeknd", genres: ["pop", "electronic"], mood: "Hype", tempo: "high" },
    { id: 3, title: "Save Your Tears", artist: "The Weeknd", genres: ["pop"], mood: "Happy", tempo: "medium" },
    { id: 4, title: "After Hours", artist: "The Weeknd", genres: ["pop", "electronic"], mood: "Chill", tempo: "medium" },
    { id: 5, title: "Levitating", artist: "Dua Lipa", genres: ["pop"], mood: "Happy", tempo: "high" },
    { id: 6, title: "Don't Start Now", artist: "Dua Lipa", genres: ["pop"], mood: "Hype", tempo: "high" },
    { id: 7, title: "Physical", artist: "Dua Lipa", genres: ["pop"], mood: "Hype", tempo: "high" },
    { id: 8, title: "Break My Heart", artist: "Dua Lipa", genres: ["pop"], mood: "Chill", tempo: "medium" },
    { id: 9, title: "Cruel Summer", artist: "Taylor Swift", genres: ["pop"], mood: "Happy", tempo: "medium" },
    { id: 10, title: "Anti-Hero", artist: "Taylor Swift", genres: ["pop"], mood: "Chill", tempo: "medium" },
    { id: 11, title: "Shake It Off", artist: "Taylor Swift", genres: ["pop"], mood: "Happy", tempo: "high" },
    { id: 12, title: "Blank Space", artist: "Taylor Swift", genres: ["pop"], mood: "Happy", tempo: "medium" },
    { id: 13, title: "Heat Waves", artist: "Glass Animals", genres: ["pop", "indie"], mood: "Chill", tempo: "medium" },
    { id: 14, title: "The Less I Know The Better", artist: "Tame Impala", genres: ["indie", "electronic"], mood: "Chill", tempo: "medium" },
    { id: 15, title: "Shape of You", artist: "Ed Sheeran", genres: ["pop"], mood: "Happy", tempo: "medium" },
    { id: 16, title: "Perfect", artist: "Ed Sheeran", genres: ["pop"], mood: "Chill", tempo: "slow" },
    { id: 17, title: "Bad Guy", artist: "Billie Eilish", genres: ["pop", "electronic"], mood: "Chill", tempo: "medium" },
    { id: 18, title: "Ocean Eyes", artist: "Billie Eilish", genres: ["pop"], mood: "Focus", tempo: "slow" },
    { id: 19, title: "Lover", artist: "Taylor Swift", genres: ["pop"], mood: "Chill", tempo: "slow" },
    { id: 20, title: "Style", artist: "Taylor Swift", genres: ["pop"], mood: "Hype", tempo: "medium" }
];

const users = []; // In-memory user store

module.exports = {
    songs,
    users,
    genres,
    moods
};
