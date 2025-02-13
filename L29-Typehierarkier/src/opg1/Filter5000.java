package opg1;

public class Filter5000 implements Filter{
    @Override
    public boolean accept(Measurable x) {
        return x.getMeasure() > 5000;
    }
}
