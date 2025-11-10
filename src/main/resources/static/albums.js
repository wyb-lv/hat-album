document.addEventListener('DOMContentLoaded', function() {
    // Fetch and populate albums table
    function populateAlbumsTable() {
        const tbody = document.querySelector('#albums-table tbody');
        if (!tbody) return;

        fetch('/api/albums', {
            method: 'GET',
            headers: { 'Content-Type': 'application/json' }
        })
        .then(response => response.json())
        .then(albums => {
            tbody.innerHTML = '';
            albums.forEach(album => {
                const row = document.createElement('tr');
                row.innerHTML = `
                    <td>${album.id}</td>
                    <td>${album.name}</td>
                    <td>${album.year}</td>
                    <td>$${album.price.toFixed(2)}</td>
                    <td>${album.description}</td>
                    <td>${album.category}</td>
                    <td class="action-buttons">
                        <a href="/album-form.html?id=${album.id}">Update</a> |
                        <a href="#" onclick="deleteAlbum(${album.id})">Delete</a>
                    </td>
                `;
                tbody.appendChild(row);
            });
        })
        .catch(error => {
            console.error('Error fetching albums:', error);
            alert('Failed to load albums');
        });
    }

    // Delete an album
    window.deleteAlbum = function(id) {
        if (confirm('Are you sure you want to delete this album?')) {
            fetch(`/api/albums/${id}`, {
                method: 'DELETE',
                headers: { 'Content-Type': 'application/json' }
            })
            .then(response => {
                if (response.ok) {
                    populateAlbumsTable();
                } else {
                    throw new Error('Failed to delete album');
                }
            })
            .catch(error => {
                console.error('Error deleting album:', error);
                alert(error.message);
            });
        }
    }

    populateAlbumsTable();
});