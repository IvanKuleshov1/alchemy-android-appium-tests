Автотест для Android-приложения Алхимия:Головоломка &quot;com.ilyin.alchemy&quot;. https://play.google.com/store/apps/details?id=com.ilyin.alchemy, проверяющий увеличение количества подсказок после просмотра rewarded-рекламы (с 2 до 4).
- java 22
- appium 8.6.0
- junit 5
- android 11 (api 30)

для запуска нужно: 
- поднять appium server на `http://127.0.0.1:4723`
- запустить сам эмулятор (android 11)
- установить com.ilyin.alchemy (c интеграцией google play)

запуск теста командой:

`mvn clean test -Dtest=AlchemyHintsRewardTest`
