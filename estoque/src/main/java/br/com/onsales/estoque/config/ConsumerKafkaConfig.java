package br.com.onsales.estoque.config;


import br.com.onsales.estoque.dto.ProdutoCriadoEvent;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.*;
import org.springframework.kafka.listener.ContainerProperties;
import org.springframework.kafka.support.serializer.JsonDeserializer;
import org.springframework.kafka.support.serializer.JsonSerializer;

import java.util.HashMap;
import java.util.Map;

@Configuration
@EnableKafka
public class ConsumerKafkaConfig {
    //para micro o consumidor pode ter que configurar um produtor! lembrete pessoal.
    @Value("${spring.kafka.bootstrap-servers:localhost:9092}")
    private String bootstrapAddress;

//    @Bean
//    public ConsumerFactory<String, ProdutoCriadoEvent> consumerFactory() {
//        Map<String, Object> props = new HashMap<>();
//
//        props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapAddress);
//        props.put(ConsumerConfig.GROUP_ID_CONFIG, "grupo-estoque-v2");
//        props.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
//        props.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, JsonDeserializer.class);
//
//        props.put(
//                ConsumerConfig.MAX_POLL_RECORDS_CONFIG, 100);
//        props.put(
//                ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "earliest");
//
//        props.put(
//                ConsumerConfig.ALLOW_AUTO_CREATE_TOPICS_CONFIG, false);
//        props.put(
//                ConsumerConfig.ENABLE_AUTO_COMMIT_CONFIG, false);
//
//
//        // IMPORTANTE para JSON
//        props.put(JsonDeserializer.TRUSTED_PACKAGES, "br.com.onsales.estoque.dto");
//        props.put(JsonDeserializer.VALUE_DEFAULT_TYPE, br.com.onsales.estoque.dto.ProdutoCriadoEvent.class.getName());
//        // usar quando o sistema for microserviço, a ação ignora campos novos enviado.
//        //props.put(JsonDeserializer.FAIL_ON_UNKNOWN_PROPERTIES, false);
//
//        return new DefaultKafkaConsumerFactory<>(props);
//    }
@Bean
public ConsumerFactory<String, ProdutoCriadoEvent> consumerFactory() {

    JsonDeserializer<ProdutoCriadoEvent> deserializer =
            new JsonDeserializer<>(ProdutoCriadoEvent.class);

    deserializer.addTrustedPackages("br.com.onsales.estoque.dto");
    deserializer.setUseTypeHeaders(false);

    Map<String, Object> props = new HashMap<>();
    props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapAddress);
    props.put(ConsumerConfig.GROUP_ID_CONFIG, "grupo-estoque-v2");
    props.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);

    return new DefaultKafkaConsumerFactory<>(
            props,
            new StringDeserializer(),
            deserializer
    );
}

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, ProdutoCriadoEvent>
    kafkaListenerContainerFactory() {

        ConcurrentKafkaListenerContainerFactory<String, ProdutoCriadoEvent> factory =
                new ConcurrentKafkaListenerContainerFactory<>();

        factory.setConsumerFactory(consumerFactory());

        factory.getContainerProperties().setAckMode(ContainerProperties.AckMode.MANUAL);

        return factory;
    }


    @Bean
    public ProducerFactory<String, Object> dltProducerFactory() {

        Map<String, Object> props = new HashMap<>();

        props.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapAddress);
        props.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
        props.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, JsonSerializer.class);

        props.put(JsonSerializer.ADD_TYPE_INFO_HEADERS, false);

        return new DefaultKafkaProducerFactory<>(props);
    }
    @Bean
    public KafkaTemplate<String, Object> dltKafkaTemplate(
            ProducerFactory<String, Object> dltProducerFactory
    ) {
        return new KafkaTemplate<>(dltProducerFactory);
    }
}
