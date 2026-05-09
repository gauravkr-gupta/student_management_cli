package dto;

public interface IDbOperation<T> {

    public String create(T obj);

    public T get();

    public String update(T obj);

    public void remove();
}