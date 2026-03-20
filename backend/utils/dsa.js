// 1. HashMap for O(1) lookups (Built-in Map in JS is already a hash map)
class SongMap {
    constructor(songs) {
        this.map = new Map();
        songs.forEach(song => this.map.set(song.id, song));
    }
    getSong(id) {
        return this.map.get(id);
    }
}

// 2. Trie for fast prefix-based search
class TrieNode {
    constructor() {
        this.children = {};
        this.isEndOfWord = false;
        this.songIds = []; // Stores IDs of songs matching this prefix
    }
}

class Trie {
    constructor() {
        this.root = new TrieNode();
    }

    insert(word, songId) {
        let node = this.root;
        for (let char of word.toLowerCase()) {
            if (!node.children[char]) {
                node.children[char] = new TrieNode();
            }
            node = node.children[char];
            if (!node.songIds.includes(songId)) {
                node.songIds.push(songId);
            }
        }
        node.isEndOfWord = true;
    }

    search(prefix) {
        let node = this.root;
        for (let char of prefix.toLowerCase()) {
            if (!node.children[char]) return [];
            node = node.children[char];
        }
        return node.songIds;
    }
}

// 3. Graph for song relationships (BFS/DFS)
class MusicGraph {
    constructor() {
        this.adjacencyList = new Map();
    }

    addSong(songId) {
        if (!this.adjacencyList.has(songId)) {
            this.adjacencyList.set(songId, []);
        }
    }

    addEdge(songId1, songId2) {
        this.adjacencyList.get(songId1).push(songId2);
        this.adjacencyList.get(songId2).push(songId1);
    }

    bfs(startSongId, depth = 2) {
        const queue = [{ id: startSongId, d: 0 }];
        const visited = new Set([startSongId]);
        const result = [];

        while (queue.length > 0) {
            const { id, d } = queue.shift();
            if (d > 0) result.push(id);
            if (d >= depth) continue;

            for (const neighbor of this.adjacencyList.get(id) || []) {
                if (!visited.has(neighbor)) {
                    visited.add(neighbor);
                    queue.push({ id: neighbor, d: d + 1 });
                }
            }
        }
        return result;
    }
}

// 4. MaxHeap for Top-K Ranking
class MaxHeap {
    constructor() {
        this.heap = [];
    }

    insert(item) { // item: { score, data }
        this.heap.push(item);
        this.bubbleUp();
    }

    bubbleUp() {
        let index = this.heap.length - 1;
        while (index > 0) {
            let parentIndex = Math.floor((index - 1) / 2);
            if (this.heap[index].score <= this.heap[parentIndex].score) break;
            [this.heap[index], this.heap[parentIndex]] = [this.heap[parentIndex], this.heap[index]];
            index = parentIndex;
        }
    }

    extractMax() {
        if (this.heap.length === 0) return null;
        if (this.heap.length === 1) return this.heap.pop();
        const max = this.heap[0];
        this.heap[0] = this.heap.pop();
        this.bubbleDown();
        return max;
    }

    bubbleDown() {
        let index = 0;
        while (true) {
            let leftChild = 2 * index + 1;
            let rightChild = 2 * index + 2;
            let swap = null;

            if (leftChild < this.heap.length) {
                if (this.heap[leftChild].score > this.heap[index].score) {
                    swap = leftChild;
                }
            }

            if (rightChild < this.heap.length) {
                if (
                    (swap === null && this.heap[rightChild].score > this.heap[index].score) ||
                    (swap !== null && this.heap[rightChild].score > this.heap[leftChild].score)
                ) {
                    swap = rightChild;
                }
            }

            if (swap === null) break;
            [this.heap[index], this.heap[swap]] = [this.heap[swap], this.heap[index]];
            index = swap;
        }
    }

    extractTopK(k) {
        const result = [];
        for (let i = 0; i < k && this.heap.length > 0; i++) {
            result.push(this.extractMax().data);
        }
        return result;
    }
}

// 5. Manhattan Distance for similarity
function calculateManhattanDistance(user1DNA, user2DNA) {
    let distance = 0;
    for (let key in user1DNA) {
        distance += Math.abs((user1DNA[key] || 0) - (user2DNA[key] || 0));
    }
    return distance;
}

module.exports = {
    SongMap,
    Trie,
    MusicGraph,
    MaxHeap,
    calculateManhattanDistance
};
