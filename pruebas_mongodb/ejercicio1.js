"Medicion:"([
    {
        "sensorId": 1,
        "ts(fecha)":ISODate("2026-01-22"),
        "tipo (“temp”, “hum”)": "hum",
        "valor": 34.5,
        "ubicación": "santiago"
    },
    {
        "sensorId": 2,
        "ts(fecha)":ISODate("2026-01-06"),
        "tipo (“temp”, “hum”)": "temp",
        "valor": 10,
        "ubicación": "santiago"
    },
    {
        "sensorId": 1,
        "ts(fecha)":ISODate("2026-01-10"),
        "tipo (“temp”, “hum”)": "hum",
        "valor": 45,
        "ubicación": "santiago"
    }
])

db.mediciones.find({
    "sensorId": 1,
    "ts(fecha)": {
        $gte: new Date(new Date().getTime - (24 * 3600 * 1000))
    }
})


db.mediciones.find({"valor":{
    $gte: 20
}})

db.mediciones.updateMany(
    { "sensorId": 1 },
    { $set: {"ts(fecha)": new Date(new Date().getTime())}}
)

db.mediciones.deleteMany(
    {"ts(fecha)" :{$lt: new Date("2026-01-10")}}
)