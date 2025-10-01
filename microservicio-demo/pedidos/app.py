from flask import Flask, jsonify
import requests
app = Flask(__name__)
@app.route('/pedidos')
def get_pedidos():
    # Llama al servicio de usuarios por su nombre de servicio en Compose
    usuarios = requests.get("http://usuarios:3001/usuarios", timeout=3).json()
    return jsonify({
        "pedidoId": 101,
        "cliente": usuarios[0]["nombre"],
        "producto": "Café"
    })
@app.route('/createPedido/{}')
def create_pedido():
    inventario = requests.get("http://inventario:29876/stock/getStock",timeout=3).json()
    if(inventario.disponible != True):
        return jsonify({
            "status":'Error',
            "code":400,
            "message":'No hay suficiente producto del que esta solicitando'
        })
    
@app.route('/health')    
def check_health():
    return jsonify({
       "status": 'OK',
        "code": 200,
        "message": 'Service is running'
    });
if __name__ == '__main__':
    app.run(host='0.0.0.0', port=3002)