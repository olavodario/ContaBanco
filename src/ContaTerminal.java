import java.util.Scanner;

public class ContaTerminal {
	public static void main (String[] args) throws Exception {
		
		//TODO: Conhecer e importar a classse 'Scanner'
		
		Scanner sc = new Scanner(System.in);
		int numUser;
		int numAgency;
		String clientName;
		double moneyBalance;
		
		//Exibir as mensagens para o nosso usuário
		
		System.out.println("Seja bem vindo!");
		System.out.println("Para criar sua conta no banco inserir e consultar seu saldo, por gentileza, insira os dados abaixo: ");
		
		//Obter pelo scanner os valores digitados no terminal
		
		System.out.printf("Número de usuário: ");
		numUser = sc.nextInt();
		sc.nextLine();
		
		System.out.printf("Número da agencia: ");
		numAgency = sc.nextInt();
		sc.nextLine();
		
		System.out.printf("Nome completo: ");
		clientName = sc.nextLine();
		
		System.out.printf("Saldo na conta: R$");
		moneyBalance = sc.nextDouble();
		sc.nextLine();
		
		System.out.println("");
		System.out.println("----------------------------------------------------------");
		System.out.println("");
		
		//Exibir a mensagem da conta criada
		
		System.out.printf("Olá %s, obrigado por criar uma conta em nosso banco, sua agência é %d, conta %d e seu saldo R$%.2f já está disponível para saque. \n", clientName, numAgency, numUser, moneyBalance);
	}

}
