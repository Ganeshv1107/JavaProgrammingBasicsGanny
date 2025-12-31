package Day12;

public class box {
	
	int length,width,height;
	
	box()
	{
		length=10;
		width=20;
		height=30;
		
	}
	
	box(int l,int w,int h)
	{
		length=l;
		width=w;
		height=h;
	}
	
	box(int dep)
	{
		width=length=height=dep;
	}
	
	int volume()
	{
		return(length*height*width);
	}
	

}
