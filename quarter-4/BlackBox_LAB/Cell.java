public class Cell
{
    private char content;
    private boolean revealed;

    public Cell(char content)
    {
        this.content = content;
        this.revealed = false;
    }

    public char getContent()
    {
        return content;
    }

    public boolean revealed()
    {
        return revealed;
    }

    public void reveal()
    {
        revealed = true;
    }

    public String toString()
    {
        if (revealed || content == '.' || !isMirror())
        {
            return String.valueOf(content);
        }
        else
        {
            return ".";
        }
    }

    public boolean isMirror()
    {
        return content == '/' || content == '\\';
    }
}
