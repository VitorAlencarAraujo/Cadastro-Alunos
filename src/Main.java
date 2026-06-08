void main () {

    Scanner sc = new Scanner(System.in);

    String[] nomes = new String[10];
    int[] idades = new int[10];
    String[] cursos = new String[10];

    int totalAlunos = 0;
    int opcao = -1;

    while (opcao != 5) {

        System.out.println("""
                ===== SISTEMA DE CADASTRO DE ALUNOS =====
                
                1 - Cadastrar aluno
                2 - Listar alunos
                3 - Buscar aluno pelo nome
                4 - Remover aluno
                5 - Sair
                
                Escolha uma opção:""");

        opcao = sc.nextInt();

        if (opcao == 1){

            if (totalAlunos == 10){
                System.out.println("A lista já esta cheia!");
                continue;
            }
            
            System.out.println("Informe o nome do aluno: ");
            nomes[totalAlunos] = sc.next();

            System.out.println("Informe a idade: ");
            idades[totalAlunos] = sc.nextInt();

            System.out.println("Informe o curso do aluno: ");
            cursos[totalAlunos] = sc.next();

            System.out.println("Cadastro Realizado!");
            totalAlunos++;

        } else if (opcao == 2) {
            for (int i = 0; i < totalAlunos; i++){
                System.out.println("\nAluno "+ (i + 1));
                System.out.println("Nome: " + nomes[i]);
                System.out.println("Idade: " + idades[i]);
                System.out.println("Curso: " + cursos[i]);
            }
        } else if (opcao == 3) {
            System.out.println("Informe o nome do aluno para busca: ");
            String busca = sc.next();

            for (int i = 0; i < totalAlunos; i++){
                if (busca.equalsIgnoreCase(nomes[i])){
                    System.out.println("---- ALUNO ENCONTRADO ----");
                    System.out.println("Nome: " + nomes[i]);
                    System.out.println("Idade: " + idades[i]);
                    System.out.println("Curso: " + cursos[i]);
                }
            }
        } else if (opcao == 4) {
            System.out.println("Qual aluno deseja remover?");
            String remover = sc.next();

            boolean encontrado = false;

            for (int i = 0; i < totalAlunos; i++) {
                if (remover.equalsIgnoreCase(nomes[i])) {

                    for (int j = i; j < totalAlunos - 1; j++) {
                        nomes[j] = nomes[j + 1];
                        idades[j] = idades[j + 1];
                        cursos[j] = cursos[j + 1];
                    }

                    nomes[totalAlunos - 1] = null;
                    idades[totalAlunos - 1] = 0;
                    cursos[totalAlunos - 1] = null;

                    totalAlunos--;

                    System.out.println("Aluno removido com sucesso!");
                    encontrado = true;
                    break;
                }
            }
            if (!encontrado) {
                System.out.println("Aluno não encontrado!");
            }
        }
    }
    System.out.println("Ecerrando...");
}