package com.example.my_app

import com.example.myapp.R

object SampleData {

    val items = listOf(
        ListItem(
            title = "Макс Ферстапен",
            description = "4-х кратный чемпион формулы-1",
            imageResId = R.drawable.img
        ),
        ListItem(
            title = "Ландо Норрис",
            description = "Гонщик команды МакЛарен в формуле-1. Титулов пока нет",
            imageResId = R.drawable.img_1
        ),
        ListItem(
            title = "Оскар Пиастри",
            description = "Молодой гонщик МакЛарен. Эти трое 7-го декабря боролись за чемпионство 2025. Если мое лицо не выражает радости, значит Макс Ферстапен не получил свой пятый титул. Если я плачу, значит ЧМ стал Оскар Пиастри",
                    imageResId = R.drawable.img_2
        ),
        ListItem(
            title = "Шарль Леклер",
            description = "Он в Феррари. Его жалко",
            imageResId = R.drawable.img_3
        ),
        ListItem(
            title = "Льюис Хэмилтон",
            description = "Теперь в Феррари. Его жалко ещё больше — в Мерседес он взял 7 титулов",
            imageResId = R.drawable.img_4
        ),
        ListItem(
            title = "Айзек Хаджар",
            description = "Выступал за Racing Bulls, теперь подписан в Red Bull Racing. Молодец малыш!",
            imageResId = R.drawable.img_5
        ),
    )
}
