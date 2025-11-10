document.addEventListener('DOMContentLoaded', function() {
    const form = document.querySelector('#album-form');
    const id = new URLSearchParams(window.location.search).get('id');

    // Populate form for editing
    if (id) {
        fetch(`/api/albums/${id}`, {
            method: 'GET',
            headers: { 'Content-Type': 'application/json' }
        })
        .then(response => response.json())
        .then(album => {
            document.querySelector('#name').value = album.name;
            document.querySelector('#year').value = album.year;
            document.querySelector('#price').value = album.price;
            document.querySelector('#description').value = album.description;
            document.querySelector('#category').value = album.category;
        })
        .catch(error => {
            console.error('Error fetching album:', error);
            alert('Failed to load album data');
        });
    }

    // Handle form submission
    if (form) {
        form.addEventListener('submit', function(event) {
            event.preventDefault();
            
            const albumData = {
                name: form.querySelector('#name').value,
                year: parseInt(form.querySelector('#year').value),
                price: parseFloat(form.querySelector('#price').value),
                description: form.querySelector('#description').value,
                category: form.querySelector('#category').value
            };

            const method = id ? 'PUT' : 'POST';
            const url = id ? `/api/albums/${id}` : '/api/albums';

            fetch(url, {
                method: method,
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify(albumData)
            })
            .then(response => {
                if (response.ok) {
                    window.location.href = '/albums.html';
                } else {
                    return response.json().then(err => { throw new Error(err.message); });
                }
            })
            .catch(error => {
                console.error('Error saving album:', error);
                const errorDiv = document.createElement('div');
                errorDiv.className = 'error';
                errorDiv.textContent = error.message || 'Failed to save album';
                form.appendChild(errorDiv);
            });
        });
    }
});