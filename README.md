А1. [10, 2, 3] true false 
b ссылается на массив а, сл-но изменение массива b влечёт за собой изменение массива а.с - просто копия массива а, сл-но это отдельный никак не связанный с массивом а массив с. 
А2. null 0 false NullPointerException
name получил ссылочный тип null, для этого типа нельзя вызывать length, мы не можем найти длину null.
А3. Parent: Object   Child: String
Потому что для Child существует и метод show(Object) и метод show(String).Тк string конкретнее чем object, то он выбирается для вывода.В общем мы перегрузили этот метод, надо было написать @Override для переопределения метода и проблем не возникло бы.
А4. Вывод строки b2 a2:boom a3
А5.Если удалить последнюю строку - вывод c3. Последняя строка не компилируется, потому что мы в переменную типа int пытаемся поместить переменную типа string, а преобразовать string в int мы не можем
А6. 2 false. Можно создать метод equals где будет происходить сравнение точек напрямую а не сравнение их ссылок при использовании хеш таблиц
А7. fig kiwi pear banana. thenComparing означает что мы будем ещё раз сортировать. Если первый раз сортировка была по длине строк, то след сортировка - по алфавиту.
А8.
List<String> result = students.stream()
  .filter(s -> s.getGrade() >= 4)
  .map(s -> s.getName().toUpperCase())
  .sorted()
  .collect(Collectors.toList());
В общем мы заменили циклы и условия на понятные операции
B. 1 ошибка private static int issued; - если мы установим issued как static, то счётчик книг для всех предметов в классе Library будет одинаковым, надо убрать static
2 ошибка if (left < 0) {throw new IllegalStateException("Нет в наличии: " + title); - если книг будет 0 то он выдаст книгу и запишет в счётчик -1 - это бред, надо написать условие left <= 0
3 ошибка int left = stock.get(title); - если книги нет мы ей присваиваем null, а потом следующим же шагом появляется ошибка, потому что на null у нас никакой проверки нет, надо написать в условии if (left == null || left <= 0) и тд
Весь код :
class Library {
    private final Map<String, Integer> stock = new HashMap<>();

    private int issued;

    void addBook(String title, int copies) {
        stock.put(title, stock.getOrDefault(title, 0) + copies);
    }

    void issue(String title) {
        Integer left = stock.get(title);

        if (left == null || left <= 0) {
            throw new IllegalStateException("Нет в наличии: " + title);
        }

        stock.put(title, left - 1);
        issued++;
    }

    int left(String title) {
        return stock.getOrDefault(title, 0);
    }

    int getIssued() {
        return issued;
    }
}
