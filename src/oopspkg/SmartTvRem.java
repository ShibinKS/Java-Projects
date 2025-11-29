package oopspkg;

interface TvRemote{
	public void channelUp();
	public void channelDown();
}

interface SmartTvRemote extends TvRemote{
	public void youTube();
	public void prime();
}

class TV implements SmartTvRemote{

	@Override
	public void channelUp() {
		System.out.println("0001");
		
	}

	@Override
	public void channelDown() {
		System.out.println("0000");
		
	}

	@Override
	public void youTube() {
		System.out.println("Youtube Loads");
		
	}

	@Override
	public void prime() {
		System.out.println("Prime Loads");
		
	}
	
}

public class SmartTvRem {

	public static void main(String[] args) {
		SmartTvRemote ob=new TV();
		ob.channelDown();
		ob.channelUp();
		ob.youTube();
		ob.prime();

	}

}
