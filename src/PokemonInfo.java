
//インターフェースで共通機能を実装する為のクラス
public class PokemonInfo implements Pokemon{
	private int number;
	private String name;
	private String type;
	/*フィールドに定義した値をPokemonInfoメソッドで受け取るようにしている。

引数として図鑑番号、名前、タイプを設定する。

引数として受け取る事で、後の取得メソッドで具体的な値を入れて実装しようかなと考えている。

thisでフィールド変数からデータを取得する。

	 */
	public PokemonInfo(int number,String name,String type) {
		this.number = number;
		this.name = name;
		this.type = type;
	}

	//インターフェースで定義した機能を実装する。
	@Override

	//図鑑番号を取得
	public int getNumber() {
		return this.number;
	}
	//ポケモンの名前を取得
	public String getName() {
		return this.name;
	}
	//ポケモンのタイプを取得
	public String getType() {
		return this.type;
	}


}