package agency;
import java.util.List;
import java.util.function.Predicate;

public class IntersectionCriterion<T> implements Predicate<T> {
    private final List<Predicate<T>> criteria;

    public IntersectionCriterion(List<Predicate<T>> criteria) {
        if (criteria == null || criteria.isEmpty()) {
            throw new IllegalArgumentException("The list of criteria cannot be null or empty");
        }
        this.criteria = criteria;
    }
    @Override
    public boolean test(T t) {
        for (Predicate<T> criterion : criteria) {
            if (!criterion.test(t)) {
                return false;
            }
        }
        return true;
    }
}

