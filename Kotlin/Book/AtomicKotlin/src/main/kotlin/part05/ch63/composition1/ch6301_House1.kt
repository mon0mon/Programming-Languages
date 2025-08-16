package part05.ch63.composition1

interface Building
interface Kitchen

interface House: Building {
    val kitchen: Kitchen
}
