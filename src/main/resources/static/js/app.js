document.addEventListener('DOMContentLoaded', function() {
    const counterDisplay = document.getElementById('counter');
    const clickBtn = document.getElementById('clickBtn');
    const resetBtn = document.getElementById('resetBtn');
    const status = document.getElementById('status');

    // Load initial counter value
    loadCounter();

    // Click button event
    clickBtn.addEventListener('click', function() {
        incrementCounter();
    });

    // Reset button event
    resetBtn.addEventListener('click', function() {
        if (confirm('Tem certeza que deseja resetar o contador?')) {
            resetCounter();
        }
    });

    function loadCounter() {
        fetch('/api/counter')
            .then(response => response.json())
            .then(data => {
                counterDisplay.textContent = data.count;
                showStatus('Carregado', 'success', 2000);
            })
            .catch(error => {
                console.error('Erro ao carregar contador:', error);
                showStatus('Erro ao carregar', 'error', 3000);
            });
    }

    function incrementCounter() {
        fetch('/api/counter/increment', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            }
        })
            .then(response => response.json())
            .then(data => {
                counterDisplay.textContent = data.count;
                // Add pulse animation
                counterDisplay.classList.add('pulse');
                setTimeout(() => counterDisplay.classList.remove('pulse'), 600);
                showStatus('Clique registrado!', 'success', 2000);
            })
            .catch(error => {
                console.error('Erro ao incrementar contador:', error);
                showStatus('Erro ao registrar clique', 'error', 3000);
            });
    }

    function resetCounter() {
        fetch('/api/counter/reset', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            }
        })
            .then(() => {
                counterDisplay.textContent = '0';
                showStatus('Contador resetado!', 'success', 2000);
            })
            .catch(error => {
                console.error('Erro ao resetar contador:', error);
                showStatus('Erro ao resetar', 'error', 3000);
            });
    }

    function showStatus(message, type, duration) {
        status.textContent = message;
        status.className = 'status ' + type;
        
        setTimeout(() => {
            status.textContent = '';
            status.className = 'status';
        }, duration);
    }
});
