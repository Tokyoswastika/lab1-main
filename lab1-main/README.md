# Code Review: BmiCalculator

## Comments / Suggestions

№,Зауваження (Original Suggestion),Статус Реалізації та Пояснення
1.,Class names should use PascalCase., Виправлено: Клас перейменовано з humanIMB на BmiCalculator (використано PascalCase).
2.,Each class should be placed in a separate file., Виконано: Клас BmiCalculator винесено в окремий файл (BmiCalculator.java) для коректної модульності.
3.,Class fields should be private to maintain encapsulation.," Виправлено: Поля weight та height оголошено як private, забезпечуючи інкапсуляцію."
4.,Do not use a static field to store the calculated IMB.," Виправлено: Статичне поле imb видалено. ІМТ тепер розраховується динамічно в методі getBmi(), прив'язуючись до конкретного об'єкта."
5.,Variables should have clear and descriptive names in lowerCamelCase., Виправлено: Змінні W та H перейменовані на weight та height (lowerCamelCase).
6.,Getters and setters should follow JavaBeans naming conventions., Виправлено: Методи перейменовані на стандартні getWeight() / setWeight() та getHeight() / setHeight().
7.,The IMB calculation should be performed inside the getImb() method.," Виправлено: Розрахунок ІМТ виконується виключно у методі getBmi() (раніше getImb()), що гарантує актуальність значення. Додано захист від ділення на нуль."
8.,Methods should have meaningful names. Rename Result() to getImbCategory()., Виправлено: Метод Result() перейменовано на getBmiCategory().
9.,The method determining the IMB category should not use intermediate variables.," Виправлено: У методі getBmiCategory() видалено непотрібну проміжну змінну, результат повертається напряму через return."
10.,Logical expressions should use the && operator instead of the bitwise &.," Виправлено: Логіка в умовах (if/else if) використовує оператор && (логічне ""І"")."
11.,"Code should follow Java Code Conventions (indentation, spacing, etc.)."," Виконано: Загальне форматування коду, відступи та розміщення дужок приведені у відповідність до загальноприйнятих Java Code Conventions."