class NestedLoop {
	public static void main(String[] args) {
		/*
			row(outer-loop): 4
			col(inner-loop): 2

			*	*
			*	*
			*	*
			*	*
		*/
		
		for (int a=1; a<5; a++) {
			for (int b=1; b<3; b++) {
				System.out.print("*\t");
			}
			System.out.print("\n");
		}
	}
}