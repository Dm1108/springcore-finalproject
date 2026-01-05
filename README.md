
## 🍃 Задание: Spring Core    
### Навигация   
#### Описание  
В задании вам предстоит разработать консольное банковское приложение на Java с использованием
Spring Framework, предоставляющее базовые функции для управления пользователями и их банковскими
счетами.  
Знания для выполнения домашней работы  
1. Основы Java:  
   Типы данных, переменные, операторы.  
   Управляющие конструкции (циклы, условные операторы).  
2. ООП в Java:  
   Классы и объекты.  
   Наследование и полиморфизм.  
   Инкапсуляция и абстракция.  
   Исключения и их обработка.  
3. Коллекции в Java:  
   работа с коллекциями, такими как List , Map , и Set .  
   Основы работы со стримами для обработки коллекций.
4. Основы Spring Framework:  
   Конфигурация Spring контекста через аннотации ( @Component , @Configuration ).  
   Внедрение зависимостей ( @Autowired ).  
   Использование @Value для извлечения конфигурационных параметров.  
   Работа с @PropertySource и свойствами приложения.  
5. Многопоточность в Java:  
   Создание и управление потоками (используется для запуска слушателя консоли в отдельном
   потоке).  
6. Работа с вводом/выводом в Java:
   Чтение данных из консоли.
   Вывод данных в консоль  
   ### Задание на разработку
   Как работает программа:
   Приложение запускается и ожидает ввода команд от пользователя через консоль. Пользователь может
   выполнять различные операции, такие как создание нового пользователя, создание счета, пополнение и
   снятие средств, перевод между счетами и закрытие счета. Все операции логируются в консоль.
   #### Входные типы операций, доступные для обработки через консоль:
1. USER_CREATE - Создание нового пользователя.
2. SHOW_ALL_USERS - Отображение списка всех пользователей.
3. ACCOUNT_CREATE - Создание нового счета для пользователя.
4. ACCOUNT_CLOSE - Закрытие счета.
5. ACCOUNT_DEPOSIT - Пополнение счета.
6. ACCOUNT_TRANSFER - Перевод средств между счетами.
7. ACCOUNT_WITHDRAW - Снятие средств со счета.
   #### Описание операций и входные параметры:
* USER_CREATE : Запрашивает у пользователя логин. Проверяет, что пользователя с таким логином еще нет в
системе. Создает нового пользователя и один счет с начальным балансом. Система должна назначить
id пользователю.
* SHOW_ALL_USERS : Не требует входных данных. Выводит список всех пользователей и данные об их
аккаунтах.
* ACCOUNT_CREATE : Запрашивает ID пользователя. Создает новый счет для указанного пользователя. Счет
создается с дефолтным балансом из настроек. Назначается уникальный id аккаунту.
* ACCOUNT_CLOSE : Запрашивает ID счета. Закрывает указанный счет, переводя остаток средств на первый
счет пользователя. Если у пользователя всего один счет, то закрывать его нельзя.
* ACCOUNT_DEPOSIT : Запрашивает ID счета и сумму. Пополняет счет на указанную сумму.
* ACCOUNT_TRANSFER : Запрашивает ID счета отправителя, ID счета получателя и сумму. Переводит средства
между счетами. Перевод между счетами разных пользвателей облагается комиссией.
* ACCOUNT_WITHDRAW : Запрашивает ID счета и сумму. Снимает указанную сумму со счета.
#### Дефолтные настройки из application.properties:
* account.default-amount: Начальный баланс каждого нового счета.
* account.transfer-commission: Комиссия за перевод другому пользователю в процентах. Между
собственными счетами комиссия не взимается.  
### Детали реализации:
#### Модель данных:
* User : Содержит поля id (уникальный идентификатор), login (логин пользователя) и accountList (список
счетов пользователя).  
* Account : Содержит поля id (уникальный идентификатор счета), userId (идентификатор пользователя,
владельца счета) и moneyAmount (текущий баланс счета).  
#### Сервисы:  
* UserService : Сервис для управления пользователями. Содержит методы для создания пользователя,
поиска пользователя по ID и получения списка всех пользователей.  
* AccountService : Сервис для управления счетами. Содержит методы для создания счета, пополнения и
снятия средств, перевода средств между счетами и закрытия счета. 
* OperationsConsoleListener : Компонент, который слушает консольный ввод и исполняет соответствующие
команды, используя сервисы.   
Разделите вашу реализацию на отдельные классы с четко определенными ответственностями, следуя
принципам SOLID и паттернам проектирования, где это применимо.  
#### Обработка ошибок
* В процессе работы приложения могут возникнуть различные исключительные ситуации. Важно
корректно обрабатывать такие ошибки и информировать пользователя о них понятным образом.
* К примерам ошибок относятся: попытка создания пользователя с уже существующим логином, попытка
доступа или операций с несуществующим счетом, ввод некорректных данных (например,
отрицательные суммы для перевода или пополнения), попытка снять сумму больше, чем доступно на
счету.
* Для каждой возможной ошибки необходимо предусмотреть вывод в консоль четкого и понятного
сообщения, которое поможет пользователю понять, что пошло не так, и как можно исправить ситуацию.
  * Например, при попытке снятия средств со счета в сумме больше, чем доступно, программа может
  вывести сообщение: "Ошибка: недостаточно средств на счету ID 123. Доступная сумма: 100.00".  
### Библиотеки для использования
  В этой работе должен использоваться только spring core, без авто-конфигураций
  Зависимости, которые вы можете использовать у себя в проекте при разработке
  \<dependency>  
  \<groupId>org.springframework</groupId>  
  \<artifactId>spring-context</artifactId>  
  \<version>6.1.5</version> тут может быть более новая версия  
  \</dependency>  
  \<dependency>  
  \<groupId>jakarta.annotation</groupId>  
  \<artifactId>jakarta.annotation-api</artifactId>  
  \<version>2.1.1</version> тут может быть более новая версия  
  \</dependency>  
### Пример работы программы
  Обратите внимание на вызываемые команды, как на них отвечает программа и как меняются данные о
  аккаунтах и суммах.  
  Please enter one of operation type:  
  -ACCOUNT_CREATE  
  -SHOW_ALL_USERS  
  -ACCOUNT_CLOSE  
  -ACCOUNT_WITHDRAW
  -ACCOUNT_DEPOSIT  
  -ACCOUNT_TRANSFER  
  -USER_CREATE 

  USER_CREATE  
  Enter login for new user:  
  Pavel Sorokin  
  User created: User{id=1, login='Pavel Sorokin',  
  /accountList=[Account{id=1, userId=1, moneyAmount=500}]}  
  Please enter one of operation type:  
  -ACCOUNT_CREATE  
  -SHOW_ALL_USERS  
  -ACCOUNT_CLOSE  
  -ACCOUNT_WITHDRAW  
  -ACCOUNT_DEPOSIT  
  -ACCOUNT_TRANSFER  
  -USER_CREATE  
  
USER_CREATE  
  Enter login for new user:  
  Vasya Pypkin  
  User created: User{id=2, login='Vasya Pypkin',  
  /accountList=[Account{id=2, userId=2, moneyAmount=500}]}  
  Please enter one of operation type:
  -ACCOUNT_CREATE  
  -SHOW_ALL_USERS  
  -ACCOUNT_CLOSE  
  -ACCOUNT_WITHDRAW  
  -ACCOUNT_DEPOSIT  
  -ACCOUNT_TRANSFER  
  -USER_CREATE  

ACCOUNT_CREATE  
  Enter the user id for which to create an account:  
  1  
  New account created with ID: 3 for user: Pavel Sorokin  
  Please enter one of operation type:  
  -ACCOUNT_CREATE  
  -SHOW_ALL_USERS  
  -ACCOUNT_CLOSE  
  -ACCOUNT_WITHDRAW  
  -ACCOUNT_DEPOSIT  
  -ACCOUNT_TRANSFER  
  -USER_CREATE  

  ACCOUNT_DEPOSIT  
  Enter account ID:  
  3  
  Enter amount to deposit:  
  100  
  Amount 100 deposited to account ID: 3  
  Please enter one of operation type:  
  -ACCOUNT_CREATE  
  -SHOW_ALL_USERS  
  -ACCOUNT_CLOSE  
  -ACCOUNT_WITHDRAW
  -ACCOUNT_DEPOSIT
  -ACCOUNT_TRANSFER
  -USER_CREATE

  ACCOUNT_TRANSFER  
  Enter source account ID:  
  3  
  Enter target account ID:  
  1  
  Enter amount to transfer:  
  600  
  Amount 600 transferred from account ID 3 to account ID 1.  
  Please enter one of operation type:  
  -ACCOUNT_CREATE  
  -SHOW_ALL_USERS  
  -ACCOUNT_CLOSE  
  -ACCOUNT_WITHDRAW  
  -ACCOUNT_DEPOSIT  
  -ACCOUNT_TRANSFER  
  -USER_CREATE  

  SHOW_ALL_USERS  
  List of all users:  
  User{id=1, login='Pavel Sorokin', accountList=[Account{id=1, userId=1,  
  /moneyAmount=1100}, Account{id=3, userId=1, moneyAmount=0}]}  
  User{id=2, login='Vasya Pypkin', accountList=[Account{id=2, userId=2,  
  /moneyAmount=500}]}  
  Please enter one of operation type:  
  -ACCOUNT_CREATE  
  -SHOW_ALL_USERS  
  -ACCOUNT_CLOSE  
  -ACCOUNT_WITHDRAW  
  -ACCOUNT_DEPOSIT  
  -ACCOUNT_TRANSFER  
  -USER_CREATE  

  ACCOUNT_TRANSFER  
  Enter source account ID:  
  1  
  Enter target account ID:  
  2  
  Enter amount to transfer:  
  1100  
  Amount 1100 transferred from account ID 1 to account ID 2.  
  Please enter one of operation type:  
  -ACCOUNT_CREATE  
  -SHOW_ALL_USERS  
  -ACCOUNT_CLOSE  
  -ACCOUNT_WITHDRAW  
  -ACCOUNT_DEPOSIT  
  -ACCOUNT_TRANSFER  
  -USER_CREATE  

  SHOW_ALL_USERS  
  List of all users:  
  User{id=1, login='Pavel Sorokin', accountList=[Account{id=1, userId=1,  
  /moneyAmount=0}, Account{id=3, userId=1, moneyAmount=0}]}  
  User{id=2, login='Vasya Pypkin', accountList=[Account{id=2, userId=2,  
  /moneyAmount=1595}]}  
  Please enter one of operation type:  
  -ACCOUNT_CREATE  
  -SHOW_ALL_USERS  
  -ACCOUNT_CLOSE  
  -ACCOUNT_WITHDRAW
  -ACCOUNT_DEPOSIT  
  -ACCOUNT_TRANSFER  
  -USER_CREATE  

  ACCOUNT_WITHDRAW  
  Enter account ID to withdraw from:  
  1  
  Enter amount to withdraw:  
  100  
  Error executing command ACCOUNT_WITHDRAW: error=No such money to withdraw  
  /from account: id=1, moneyAmount=0, attemptedWithdraw=100  
  Please enter one of operation type:  
  -ACCOUNT_CREATE  
  -SHOW_ALL_USERS  
  -ACCOUNT_CLOSE  
  -ACCOUNT_WITHDRAW  
  -ACCOUNT_DEPOSIT  
  -ACCOUNT_TRANSFER  
  -USER_CREATE

  ACCOUNT_CLOSE  
  Enter account ID to close:  
  3  
  Account with ID 3 has been closed.    
  Please enter one of operation type:    
  -ACCOUNT_CREATE  
  -SHOW_ALL_USERS  
  -ACCOUNT_CLOSE  
  -ACCOUNT_WITHDRAW  
  -ACCOUNT_DEPOSIT  
  -ACCOUNT_TRANSFER  
  -USER_CREATE  

  SHOW_ALL_USERS  
  List of all users:  
  User{id=1, login='Pavel Sorokin', accountList=[Account{id=1, userId=1,  
  /moneyAmount=0}]}  
  User{id=2, login='Vasya Pypkin', accountList=[Account{id=2, userId=2,/  
  moneyAmount=1595}]}  
  Please enter one of operation type:  
  -ACCOUNT_CREATE  
  -SHOW_ALL_USERS  
  -ACCOUNT_CLOSE  
  -ACCOUNT_WITHDRAW  
  -ACCOUNT_DEPOSIT  
  -ACCOUNT_TRANSFER  
  -USER_CREATE  

### Тестирование
1. Тестирование ввода/вывода:  
* Запустите приложение и попробуйте каждую из доступных операций через консоль. Убедитесь, что
приложение корректно принимает команды и выводит ожидаемые результаты.   
* Для операций, требующих ввода данных (например, создание пользователя или счета), проверьте
реакцию приложения на корректные и некорректные данные (отрицательные числа, несуществующие
идентификаторы, пустой ввод и т.д.). 
2. Тестирование логики операций:  
* Создание пользователя и счета: Убедитесь, что пользователь и его счет успешно создаются и
   отображаются при запросе.
* Пополнение счета: Проверьте, что сумма корректно зачисляется на счет.  
* Снятие средств и переводы: Проведите тесты на снятие средств и переводы между счетами, включая
   случаи с недостаточным балансом.  
* Закрытие счета: Проверьте процесс закрытия счета, особенно перевод средств с закрываемого счета
   на другой счет пользователя.  
3. Тестирование обработки ошибок:  
* Попробуйте выполнить операции, которые должны вызвать ошибки (например, создание пользователя
   с уже существующим логином, работа с несуществующим счетом), и убедитесь, что приложение
   корректно обрабатывает такие ситуации, выводя соответствующие сообщения об ошибках.   
4. Тестирование настроек из application.properties:    
* Измените значения account.default-amount и account.transfer-commission в файле application.properties .  
   Перезапустите приложение и убедитесь, что изменения корректно применяются (например, изменяется
   начальный баланс новых счетов и процент комиссии при переводах).

   
Помните, что хорошее тестирование включает в себя проверку не только "счастливых путей", но и
граничных условий и ситуаций, когда что-то идет не так.