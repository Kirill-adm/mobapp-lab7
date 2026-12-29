package com.example.mycity.data

import com.example.mycity.R

/**
 * Демонстрационный каталог города.
 *
 * Пять категорий и по четыре места в каждой — достаточно, чтобы
 * проверить сетки, карточки и панель деталей на любом размере экрана.
 */
object LocalPlacesDataProvider {

    val categories: List<Category> = listOf(
        Category(CategoryIds.Restaurants, R.string.category_restaurants),
        Category(CategoryIds.Parks, R.string.category_parks),
        Category(CategoryIds.Coffee, R.string.category_coffee),
        Category(CategoryIds.Cinemas, R.string.category_cinemas),
        Category(CategoryIds.Malls, R.string.category_malls)
    )

    val places: List<Place> = listOf(
        Place(
            id = "rest_1",
            categoryId = CategoryIds.Restaurants,
            name = "Северяне",
            address = "ул. Речная, 7",
            description = "Северная кухня: уха, дичь и ягодные настойки. Вечером играет живой джаз.",
            rating = 4.8,
            reviews = 312,
            hours = "12:00–23:00",
            palette = 0
        ),
        Place(
            id = "rest_2",
            categoryId = CategoryIds.Restaurants,
            name = "Терраса на крыше",
            address = "пр-т Солнечный, 12",
            description = "Летняя веранда с видом на город, средиземноморские блюда и длинные ужины.",
            rating = 4.6,
            reviews = 208,
            hours = "13:00–00:00",
            palette = 1
        ),
        Place(
            id = "rest_3",
            categoryId = CategoryIds.Restaurants,
            name = "Паста и точка",
            address = "ул. Литейная, 3",
            description = "Домашняя паста и открытая кухня: видно, как готовят каждую порцию.",
            rating = 4.4,
            reviews = 164,
            hours = "11:00–22:00",
            palette = 0
        ),
        Place(
            id = "rest_4",
            categoryId = CategoryIds.Restaurants,
            name = "Тихий дворик",
            address = "пер. Садовый, 5",
            description = "Маленький ресторан во дворе с сезонным меню и тихой музыкой.",
            rating = 4.7,
            reviews = 141,
            hours = "12:00–22:00",
            palette = 1
        ),

        Place(
            id = "park_1",
            categoryId = CategoryIds.Parks,
            name = "Парк у реки",
            address = "наб. Заречная, 1",
            description = "Большой парк вдоль реки: дорожки для бега, лодочная станция и пляж.",
            rating = 4.9,
            reviews = 526,
            hours = "06:00–23:00",
            palette = 0
        ),
        Place(
            id = "park_2",
            categoryId = CategoryIds.Parks,
            name = "Сад Липки",
            address = "ул. Липовая, 9",
            description = "Старый городской сад с вековыми липами и фонтаном в центре.",
            rating = 4.5,
            reviews = 231,
            hours = "07:00–22:00",
            palette = 1
        ),
        Place(
            id = "park_3",
            categoryId = CategoryIds.Parks,
            name = "Смотровая аллея",
            address = "гора Соколиная, 2",
            description = "Аллея на холме: с обзорной площадки виден весь город.",
            rating = 4.7,
            reviews = 187,
            hours = "круглосуточно",
            palette = 0
        ),
        Place(
            id = "park_4",
            categoryId = CategoryIds.Parks,
            name = "Ботанический сад",
            address = "ул. Оранжерейная, 14",
            description = "Коллекция редких растений и оранжереи с тропическими видами.",
            rating = 4.8,
            reviews = 274,
            hours = "09:00–19:00",
            palette = 1
        ),

        Place(
            id = "coffee_1",
            categoryId = CategoryIds.Coffee,
            name = "Кофейня №1",
            address = "ул. Центральная, 21",
            description = "Обжарка на месте, фильтр и альтернатива; по утрам свежая выпечка.",
            rating = 4.9,
            reviews = 408,
            hours = "08:00–21:00",
            palette = 0
        ),
        Place(
            id = "coffee_2",
            categoryId = CategoryIds.Coffee,
            name = "Зёрна",
            address = "пер. Кофейный, 4",
            description = "Маленькая кофейня с зерном собственной обжарки и тихим двором.",
            rating = 4.6,
            reviews = 176,
            hours = "09:00–20:00",
            palette = 1
        ),
        Place(
            id = "coffee_3",
            categoryId = CategoryIds.Coffee,
            name = "Утренний свет",
            address = "ул. Парковая, 16",
            description = "Светлая кофейня у парка: капучино, сырники и большие окна.",
            rating = 4.5,
            reviews = 129,
            hours = "07:30–20:00",
            palette = 0
        ),
        Place(
            id = "coffee_4",
            categoryId = CategoryIds.Coffee,
            name = "Кофе и книги",
            address = "ул. Библиотечная, 8",
            description = "Кофейня-читальня: полки с книгами, можно взять чашку и остаться.",
            rating = 4.8,
            reviews = 253,
            hours = "10:00–22:00",
            palette = 1
        ),

        Place(
            id = "cinema_1",
            categoryId = CategoryIds.Cinemas,
            name = "Синема Парк",
            address = "пр-т Кино, 10",
            description = "Шесть залов, большой экран и удобные кресла с подогревом.",
            rating = 4.4,
            reviews = 342,
            hours = "10:00–02:00",
            palette = 0
        ),
        Place(
            id = "cinema_2",
            categoryId = CategoryIds.Cinemas,
            name = "Люмьер",
            address = "ул. Старокино, 6",
            description = "Кинотеатр с ретро-залами и показами классики по средам.",
            rating = 4.7,
            reviews = 198,
            hours = "12:00–23:00",
            palette = 1
        ),
        Place(
            id = "cinema_3",
            categoryId = CategoryIds.Cinemas,
            name = "Звёздный зал",
            address = "ТРЦ «Атриум», 3 этаж",
            description = "Малый зал с панорамным экраном и баром с авторскими напитками.",
            rating = 4.3,
            reviews = 87,
            hours = "11:00–00:00",
            palette = 0
        ),
        Place(
            id = "cinema_4",
            categoryId = CategoryIds.Cinemas,
            name = "Кино на крыше",
            address = "ул. Крышная, 2",
            description = "Летний кинотеатр под открытым небом на крыше парковки.",
            rating = 4.8,
            reviews = 121,
            hours = "20:00–02:00",
            palette = 1
        ),

        Place(
            id = "mall_1",
            categoryId = CategoryIds.Malls,
            name = "Городской молл",
            address = "ш. Северное, 8",
            description = "Двести магазинов, фуд-корт и детский центр на верхнем этаже.",
            rating = 4.2,
            reviews = 615,
            hours = "10:00–22:00",
            palette = 0
        ),
        Place(
            id = "mall_2",
            categoryId = CategoryIds.Malls,
            name = "Галерея",
            address = "ул. Торговая, 11",
            description = "Бутики, галерея современного искусства и кинотеатр.",
            rating = 4.5,
            reviews = 289,
            hours = "10:00–22:00",
            palette = 1
        ),
        Place(
            id = "mall_3",
            categoryId = CategoryIds.Malls,
            name = "Атриум",
            address = "пр-т Мира, 25",
            description = "Светлый атриум с зимним садом, кафе и книжным магазином.",
            rating = 4.4,
            reviews = 196,
            hours = "10:00–21:00",
            palette = 0
        ),
        Place(
            id = "mall_4",
            categoryId = CategoryIds.Malls,
            name = "Молодёжный",
            address = "ул. Студенческая, 5",
            description = "Недорогие магазины, скейт-парк и кофейни для студентов.",
            rating = 4.3,
            reviews = 143,
            hours = "11:00–23:00",
            palette = 1
        )
    )
}
