document.addEventListener('DOMContentLoaded', function() {
    truncarDescripciones();
    
    initCardHovers();
});

function truncarDescripciones() {
    const descripciones = document.querySelectorAll('.descripcion');
    const maxLength = 150;
    
    descripciones.forEach(desc => {
        const texto = desc.textContent;
        if (texto.length > maxLength) {
            desc.textContent = texto.substring(0, maxLength) + '...';
        }
    });
}

function initCardHovers() {
    const cards = document.querySelectorAll('.evento-card');
    
    cards.forEach(card => {
        card.addEventListener('mouseenter', function() {
            this.classList.add('shadow-lg');
        });
        
        card.addEventListener('mouseleave', function() {
            this.classList.remove('shadow-lg');
        });
    });
}
