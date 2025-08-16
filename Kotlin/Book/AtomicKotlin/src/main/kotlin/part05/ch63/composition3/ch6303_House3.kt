package part05.ch63.composition3

import part05.ch63.composition2.Kitchen

interface Building
interface Kitchen

interface House: Building {
    val kitchens: List<Kitchen>
}
