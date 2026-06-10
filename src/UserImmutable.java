final class UserImmutable {

    private final Address address;
    private final String name;

    public UserImmutable(Address address, String name) {
        this.address = new Address(address);
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public Address getAddress() {
        return new Address(address);
    }

}
