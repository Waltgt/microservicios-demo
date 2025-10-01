const express = require('express');
const app = express();
const port = 3001;

app.get('/usuarios', (req, res) => {
    res.json([
        { id: 1, nombre: 'Juan Pérez' },
        { id: 2, nombre: 'María Gómez' },
        { id: 3, nombre: 'Carlos Sánchez' }
    ]);
});

app.get('/health', (req, res) => {
    res.json({
        status: 'OK',
        code: 200,
        message: 'Service is running'
    });
});

app.listen(port,"0.0.0.0", () => {
    console.log(`Servidor de usuarios escuchando en http://0.0.0.0:${port}`);
});