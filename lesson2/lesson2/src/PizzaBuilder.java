public class PizzaBuilder implements Builder{

private Pizza pizza=new Pizza();
    @Override
    public void setSize(SizePizza size) {
        pizza.setSize(size);
    }

    @Override
    public void setNumofPeaces(int NumofPeaces) {
        pizza.setNumofPeaces(NumofPeaces);
    }

    @Override
    public void setbasis(String basis) {
     pizza.setBasis(basis);
    }

    @Override
    public void setsauces(String sauce) {
    pizza.setSauce(sauce);
    }

    @Override
    public void setextras(Extras extras) {
     pizza.setExtras(extras);
    }
    public Pizza getResult(){
        return pizza;
    }
}
