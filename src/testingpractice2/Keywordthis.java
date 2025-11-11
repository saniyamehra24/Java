package testingpractice2;

class ReadData
{
	int col;
	int row;


ReadData(int col,int row)
{
	this.col=col;
	this.row=row;
	this.printData();
}

void printData()
{
	System.out.println(this.col+ " " + this.row);
}

void inc()
{
	this.col++;
}

}

public class Keywordthis {
	public static void main(String[] args) {
		
	}

}
