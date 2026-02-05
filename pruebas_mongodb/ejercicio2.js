ejercicio2 ([
    {
        "idCliente":1,
        "nombre":"Paco",
        "emails":["pacopaquito@hotmail.com","paquito@chocolatero.es"],
        "direcciones":["aqui","alli"]
    },
    {
        "idCliente":2,
        "nombre":"Adam",
        "emails":["adam@hotmail.com","adam@chocolatero.es"],
        "direcciones":["aqui","alli"]
    }
])
    ([
    {
        "idPedido":1,
        "idCliente":2,
        "fecha":new Date("2026-01-04"),
        "lineas":{
            "sku":1,
            "nombre":"aaa",
            "cantidad":5,
            "precio":24.6
        },
        "estado":"Enviado"
    },
    {
        "idPedido":2,
        "idCliente":1,
        "fecha":new Date("2026-01-14"),
        "lineas":{
            "sku":4,
            "nombre":"ewr",
            "cantidad":200,
            "precio":4.6
        },
        "estado":"Recibido"
    },
    {
        "idPedido":3,
        "idCliente":1,
        "fecha":new Date("2026-01-01"),
        "lineas":{
            "sku":2,
            "nombre":"gre",
            "cantidad":50,
            "precio":45.6
        },
        "estado":"En proceso"
    }
])

db.pedido.find({"idCliente":1})

db.pedido.find({"lineas.cantidad":{$gt:100}})

//consulta para ver los pedidos cuya suma de las cantidades de las lineas cumplen >100
db.pedido.aggregate([
    {
        $project: {
            _id: 0,
            idPedido: 1,
            idCliente: 1,
            fecha: 1,
            estado: 1,
            cantidadTotal: { $sum: "$lineas.cantidad" } //aqui se suman las cantidades de todas la lineas del pedido
        }
    },
    {
        $match: {
            cantidadTotal: { $gt: 100 }
        }
    }
])


db.pedido.updateOne(
    {"idPedido": 1},
    {$set: {"estado": "Recibido"}}
)

db.clientes.updateOne(
    {"idCliente": 2},
    {$set: {"emails.0":"adambrea@gmail.com"}}
)