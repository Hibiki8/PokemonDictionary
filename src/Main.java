import java.util.Scanner;

//このクラスでコンソール出力する為のクラスを作ろうとしている。
public class Main {

	public static void main(String[]args) {
		Scanner scanner = new Scanner(System.in);
		PokemonIndex pokemonDB = new PokemonIndex();
		//PokemonInfo pokemoninfo = new PokemonInfo();
		//ここでinitメソッドの引数を初期化する。
		pokemonDB.init();


		System.out.println("---ポケモンデータベースにアクセスします---");

		System.out.println("---ポケモンの情報を入力して下さい---");
		int inputNumber = scanner.nextInt();

		//ここからArrayListに登録した情報を引っ張る作業。
		
		/*最初はまだ情報が入力されていないので、見つかっていない状態を保持する(notfound = false)
		 * 
		 * 次に入力された番号が登録されている番号と合致すれば下記の情報を出力する。
		 * 　　　　　　　　　　　　　 図鑑番号
		 * 　　　　　　　　　　　　　　　↓
		 *                         名前
		 *                          ↓
		 *                        タイプ
		 * 見つからない場合は!foundでtrueで無い場合はになるので条件分岐として成立しているはず。
		 */
		boolean found = false;
		for(Pokemon p : pokemonDB.getpokemonlist()) {
			if(p.getNumber() == (inputNumber)) {
				System.out.println("---見つかりました!---");
				System.out.println("図鑑番号" + ":" + p.getNumber());
				System.out.println("名前" + ":"  + p.getName());
				System.out.println("タイプ" + ":" + p.getType());
				found = true;
				break;
			}
		}
		if(!found) {
			System.out.println("---見つかりませんでした---");
		}
		scanner.close();
	}
}
