// Variables globales
let verificacionInterval;
let intentosVerificacion = 0;
const maxIntentos = 30; // 5 minutos (30 * 10 segundos)

// Variables del servidor (se establecerán desde el HTML)
let metodoPago = '';
let numeroBoleta = '';
let totalPagar = 0;

// Función para inicializar las variables del servidor
function inicializarVariables(metodo, boleta, total) {
    metodoPago = metodo;
    numeroBoleta = boleta;
    totalPagar = total;
}

// Función para mostrar el modal de verificación
function mostrarVerificacion() {
    document.getElementById('verificacionModal').classList.remove('hidden');
}

// Función para ocultar el modal de verificación
function ocultarVerificacion() {
    document.getElementById('verificacionModal').classList.add('hidden');
}

// Función para verificar el estado del pago
async function verificarEstadoPago() {
    try {
        const formData = new FormData();
        formData.append('referencia', numeroBoleta);
        formData.append('metodoPago', metodoPago);

        const response = await fetch('/api/pago/verificar', {
            method: 'POST',
            body: formData
        });

        if (response.ok) {
            const data = await response.json();
            
            if (data.exitoso && data.pagoConfirmado) {
                // Pago confirmado, ejecutar automáticamente el botón de confirmar
                clearInterval(verificacionInterval);
                ocultarVerificacion();
                
                // Simular clic en el botón de confirmar
                const botonConfirmar = document.querySelector('button[type="submit"]');
                if (botonConfirmar) {
                    botonConfirmar.click();
                }
                return;
            }
        }
        
        intentosVerificacion++;
        if (intentosVerificacion >= maxIntentos) {
            clearInterval(verificacionInterval);
            ocultarVerificacion();
            alert('No se pudo verificar el pago. Por favor, contacta al soporte.');
        }
        
    } catch (error) {
        console.error('Error al verificar pago:', error);
        intentosVerificacion++;
        if (intentosVerificacion >= maxIntentos) {
            clearInterval(verificacionInterval);
            ocultarVerificacion();
            alert('Error de conexión. Por favor, intenta de nuevo.');
        }
    }
}

// Función para iniciar la verificación automática
function iniciarVerificacion() {
    // Iniciar verificación automática para Yape y Plin
    if (metodoPago === 'yape' || metodoPago === 'plin') {
        // Esperar 30 segundos antes de empezar a verificar
        setTimeout(() => {
            mostrarVerificacion();
            verificacionInterval = setInterval(verificarEstadoPago, 5000); // Verificar cada 5 segundos
        }, 30000);
    }

    // Para PayPal, verificar cuando regrese de la página
    if (metodoPago === 'paypal') {
        window.addEventListener('focus', () => {
            setTimeout(() => {
                mostrarVerificacion();
                verificacionInterval = setInterval(verificarEstadoPago, 10000);
            }, 5000);
        });
    }
}

// Función para limpiar intervalos (útil para limpieza)
function limpiarVerificacion() {
    if (verificacionInterval) {
        clearInterval(verificacionInterval);
    }
    intentosVerificacion = 0;
} 