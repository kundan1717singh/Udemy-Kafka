#Wait for an ack from all brokers
spring.kafka.producer.acks=all
This property should be used along with --replication-factor 5 and --config min.insync.replicas=2 so the producer would not wait for all 5 borker ack; only 2 broker ack is sufficient
===================================================================
