public class Dancer extends Person {

    private String groupName;

    public Dancer(String groupName) {
        this.groupName = groupName;
    }

    public Dancer(String name, String designation, String groupName) {
        super(name, designation);
        this.groupName = groupName;
    }

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public String dancing() {
        return "dancing in the group " + groupName;
    }

    @Override
    public String toString() {
        return super.toString() + "\ngroupName: " + groupName;
    }
}
