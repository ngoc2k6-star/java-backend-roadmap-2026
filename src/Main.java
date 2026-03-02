//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    int[] sodonhang = {10, 20, 30, 40, 50};
    int tongdonhang = 0;
    for (int i = 0; i < sodonhang.length; i++){
        tongdonhang += sodonhang[i];
    }
    int trungbinh = tongdonhang/sodonhang.length;
    System.out.println(tongdonhang);
}
