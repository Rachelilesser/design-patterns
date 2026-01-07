public class Director {
    private Builder builder;
    public Director(Builder builder){
        this.builder=builder;
    }

    public void changeBuilder(Builder newBuilder){
        this.builder = newBuilder;
    }
    public void creatPizza(){
        builder.setextras(Extras.Olives);
        builder.setsauces("tomato🍅");
        builder.setbasis("milk🥛");
        builder.setNumofPeaces(8);
        builder.setSize(SizePizza.large);
    }
}
