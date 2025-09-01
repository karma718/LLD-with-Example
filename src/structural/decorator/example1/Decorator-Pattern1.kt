package structural.decorator.example1

// Example 1
//Abstract Component
abstract class Article {
    abstract fun getTitle(): String
    abstract fun getDesc(): String
}

//Concrete Component
class NewsArticle(private var title: String, private var desc: String) : Article() {
    override fun getTitle(): String {
        return title
    }

    override fun getDesc(): String {
        return desc
    }
    companion object {
        @JvmStatic
        fun main(){

        }
    }
}
// Abstract Decorator
abstract class ArticleDecorator : Article()

//Concrete Decorator 1
class NewsArticleWithDate(private val article: Article, private val date: String) :
    ArticleDecorator() {
    override fun getTitle(): String {
        return article.getTitle() + "- $date"
    }

    override fun getDesc(): String {
        return article.getDesc()
    }
}
//Concrete Decorator 2
class NewsArticleWithSource(private val article: Article, private val source: String) :
    ArticleDecorator() {
    override fun getTitle(): String {
        return article.getTitle()
    }

    override fun getDesc(): String {
        return article.getDesc() + "- $source"
    }
}

//Client
fun main() {
    var newsArticle = NewsArticle("Article", "This is the description")

    var newsArticleWithDate = NewsArticleWithDate(newsArticle, "Sat 9 Aug 2025")
    var newsArticleWithSource = NewsArticleWithSource(newsArticle, "Anonymous")

    var newsArticleWithDateAndSource =
        NewsArticleWithSource(NewsArticleWithDate(newsArticle, "Sat 9 Aug 2025"), "Anonymous")
    println("The title is ${newsArticleWithDateAndSource.getTitle()} ")
    println("This description is ${newsArticleWithDateAndSource.getDesc()}")
}
