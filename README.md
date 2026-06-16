# Sala De Espera

Autor: Daniel Ahumada

Este repositorio simula la sala de espera de un hospital en tiempo real
Lo que se hizo fue crear un backend en donde se tome por cada usuario, un turno el cual consiste en: 

* Un numero de turno, que va aumentando segun quien lo va tomando
* el nombre del paciente
* El servicio que va a tomar en el hospital
* El respectivo estado del ticket

La solucion propuesta contemplo lo siguiente

![alt text](image.png)

en donde el tenemos dos clientes uno en react y otro concurrente, y pues la idea es que por medio se un servidor en gRPC se gestione el flujo de datos