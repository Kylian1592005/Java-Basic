class Access {
	public int publicNumber = 10;

	// private can only be accessed within this class(Access)
	private int privateNumber = 20;

	int defaultNumber = 30;

}

class AccessModifier {
	public static void main(String[] args) {
			Access access = new Access();
			System.out.println(access.publicNumber);

			System.out.println(access.defaultNumber);
	}
}