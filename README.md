# Домашнее задание «TeamCity»

## Инфраструктура

В Yandex Cloud созданы три VM в зоне `ru-central1-a`:

- TeamCity Server: 4 vCPU, 4 ГБ RAM, `jetbrains/teamcity-server`.
- TeamCity Agent: 2 vCPU, 4 ГБ RAM, `jetbrains/teamcity-agent`.
- Nexus: 2 vCPU, 4 ГБ RAM, Ubuntu 22.04. Nexus 3.14.0 установлен через Ansible playbook из задания.

## Конфигурация

Создан проект `Netology Example TeamCity` и build configuration `Build and test`.

В [`.teamcity/settings.kts`](.teamcity/settings.kts) сохранены:

- GitHub VCS root с отслеживанием всех веток;
- VCS trigger;
- шаг `mvn clean test` для веток, отличных от `master`;
- шаг `mvn clean deploy` для `master`;
- выбор загруженного в TeamCity файла Maven `nexus-settings`;
- публикация `target/*.jar` в артефакты сборки.

Адрес Nexus для публикации указан в [`pom.xml`](pom.xml). Настройки проекта синхронизируются с репозиторием через Versioned Settings. Успешная синхронизация конфигурации проверена на ревизии `924edf76cc097208c05396386a7c7ee883ee65d6`.

## Новый метод

В ветке `feature/add_reply` добавлен метод [`sayReply()`](src/main/java/plaindoll/Welcomer.java), который возвращает реплику со словом `hunter`.
