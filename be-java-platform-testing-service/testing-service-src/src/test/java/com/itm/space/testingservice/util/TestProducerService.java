package com.itm.space.testingservice.util;

import java.util.concurrent.Semaphore;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Aspect
@Service
@Getter
@RequiredArgsConstructor
public class TestProducerService {

  private final KafkaTemplate<String, Object> kafkaTemplate;

  private final Semaphore semaphore = new Semaphore(0);

  @SneakyThrows
  public void send(String topic, Object event) {
    kafkaTemplate.send(topic, event);
    semaphore.acquire();
  }

  /**
   * Синхронно отправляет сообщение в указанный топик Kafka и ожидает результата.
   * <p>
   * Этот метод отправляет переданное событие в указанный топик с использованием {@link KafkaTemplate}.
   * Он ждет завершения операции отправки, блокируя выполнение на результате вызова {@link java.util.concurrent.Future#get()}.
   * </p>
   * <p>
   * Если во время отправки возникает исключение, оно оборачивается и выбрасывается как исключение времени выполнения
   * благодаря аннотации {@link SneakyThrows}.
   * </p>
   *
   * @param topic топик Kafka, в который нужно отправить сообщение.
   * @param event объект события, который будет отправлен в качестве сообщения.
   */
  @SneakyThrows
  public void sendSync(String topic, Object event) {
    kafkaTemplate.send(topic, event)
        .get();

    semaphore.acquire();
  }

  @SneakyThrows
//    @After(value = "execution(public * com.itm.space.testingservice.kafka.consumer.EventConsumer.handle(..))")
  public void beforeReceiveMessage() {
    semaphore.release(1);
  }
}

