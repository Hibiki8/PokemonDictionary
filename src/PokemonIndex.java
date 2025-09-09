import java.util.ArrayList;

//ポケモンの個人データを保有する為のクラスを作りたい。
public class PokemonIndex {
	//ArrayListを使ってあとからポケモンを追加しても困らないデータ配列を作ろうとしてる。
			ArrayList<Pokemon>pokemonlist = new ArrayList<>();
	public void init() {
		//ここでArrayListにPokemonInfoクラスの引数に基づいてデータを保持させている。
		//コンストラクタ (int number,String name, String type)
		Pokemon pikachu = new PokemonInfo(1,"ピカチュウ","でんき");
		Pokemon bulbasaur = new PokemonInfo(2,"フシギダネ","くさ");
		Pokemon Charmander = new PokemonInfo(3,"ヒトカゲ","ほのお");
		//ここで初めてArrayListの配列にデータが保有される。
		pokemonlist.add(pikachu);
		pokemonlist.add(bulbasaur);
		pokemonlist.add(Charmander);


	}
	public ArrayList<Pokemon> getpokemonlist(){
		return this.pokemonlist;
	}
	
}
