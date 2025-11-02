package Scripts;

public class Test1 extends Generic_script{
	public void login()
	{
		Pom_test np=	new Pom_test(driver);
		np.Homepage();
		np.Login();
	}
	

}
