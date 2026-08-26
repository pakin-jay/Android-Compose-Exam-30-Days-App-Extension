package com.example.badminton_midterm.data

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.example.badminton_midterm.R
data class TrainingDay(
    @DrawableRes val imageResourceId: Int,
    @StringRes val titleResourceId: Int,
    val dayNumber: Int,
    @StringRes val descriptionResourceId: Int
)

// Note: Ensure you have a placeholder image like 'ic_badminton' in your drawable folder,
// or replace it with specific images for each day if you add them later.
val trainingDays = listOf(
    TrainingDay(R.drawable.day1, R.string.day_1_title, 1, R.string.day_1_desc),
    TrainingDay(R.drawable.day2, R.string.day_2_title, 2, R.string.day_2_desc),
    TrainingDay(R.drawable.day3, R.string.day_3_title, 3, R.string.day_3_desc),
    TrainingDay(R.drawable.day4, R.string.day_4_title, 4, R.string.day_4_desc),
    TrainingDay(R.drawable.day5, R.string.day_5_title, 5, R.string.day_5_desc),
    TrainingDay(R.drawable.day6, R.string.day_6_title, 6, R.string.day_6_desc),
    TrainingDay(R.drawable.day7, R.string.day_7_title, 7, R.string.day_7_desc),
    TrainingDay(R.drawable.day8, R.string.day_8_title, 8, R.string.day_8_desc),
    TrainingDay(R.drawable.day9, R.string.day_9_title, 9, R.string.day_9_desc),
    TrainingDay(R.drawable.day10, R.string.day_10_title, 10, R.string.day_10_desc),
    TrainingDay(R.drawable.day11, R.string.day_11_title, 11, R.string.day_11_desc),
    TrainingDay(R.drawable.day12, R.string.day_12_title, 12, R.string.day_12_desc),
    TrainingDay(R.drawable.day13, R.string.day_13_title, 13, R.string.day_13_desc),
    TrainingDay(R.drawable.day14, R.string.day_14_title, 14, R.string.day_14_desc),
    TrainingDay(R.drawable.day15, R.string.day_15_title, 15, R.string.day_15_desc),
    TrainingDay(R.drawable.day16, R.string.day_16_title, 16, R.string.day_16_desc),
    TrainingDay(R.drawable.day17, R.string.day_17_title, 17, R.string.day_17_desc),
    TrainingDay(R.drawable.day18, R.string.day_18_title, 18, R.string.day_18_desc),
    TrainingDay(R.drawable.day19, R.string.day_19_title, 19, R.string.day_19_desc),
    TrainingDay(R.drawable.day20, R.string.day_20_title, 20, R.string.day_20_desc),
    TrainingDay(R.drawable.day21, R.string.day_21_title, 21, R.string.day_21_desc),
    TrainingDay(R.drawable.day22, R.string.day_22_title, 22, R.string.day_22_desc),
    TrainingDay(R.drawable.day23, R.string.day_23_title, 23, R.string.day_23_desc),
    TrainingDay(R.drawable.day24, R.string.day_24_title, 24, R.string.day_24_desc),
    TrainingDay(R.drawable.day25, R.string.day_25_title, 25, R.string.day_25_desc),
    TrainingDay(R.drawable.day26, R.string.day_26_title, 26, R.string.day_26_desc),
    TrainingDay(R.drawable.day27, R.string.day_27_title, 27, R.string.day_27_desc),
    TrainingDay(R.drawable.day28, R.string.day_28_title, 28, R.string.day_28_desc),
    TrainingDay(R.drawable.day29, R.string.day_29_title, 29, R.string.day_29_desc),
    TrainingDay(R.drawable.day30, R.string.day_30_title, 30, R.string.day_30_desc)
)