# Learning project for Debezium

## Background
This project is part of the learning process of Debezium 
and based on https://www.youtube.com/watch?v=gurxMenlj9E.

## How-to-run the application?
1. **docker-compose up -v**
2. Create a **Postgres Server** on the Postgres Admin UI under localhost:5051/.
![postgres_server_registration.png](static/postgres_server_registration.png)
3. **Create the customer and employee schemas** required in the debezium.json.
![add_customer_table.png](static/add_customer_table.png)
4. Once it is done, we have to register the connector 
( under **localhost:8083/connectors** we can check availabilities).
With a **POST request**, we can add the connector listed in **debezium.json**.
5. Run the following command to create a kafkacat image that will look 
up for any changes on customer table: **docker run --tty --network 
debezium-example_default confluentinc/cp-kafkacat kafkacat 
-b kafka:9092 -C -s key=s -s value=avro -r 
http:/schema-registry:8081 -t postgres.public.customer**
(*Run it twice if any issues are experienced.*)
![update.png](static/update.png)
6. Insert a Customer and check that the update has arrived:
![added_customer.png](static/added_customer.png)
7. Update the Customer to see that update information has appeared as well:
![updated_customer.png](static/updated_customer.png)