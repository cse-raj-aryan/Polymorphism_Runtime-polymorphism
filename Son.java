class Son extends Father{
	@Override
	public void career()
	{
		System.out.println("Future Doctor");     //Method Overriding
	}


	@Override
	public final void marriage()
	{
		System.out.println("Love Marriage");
	}
}