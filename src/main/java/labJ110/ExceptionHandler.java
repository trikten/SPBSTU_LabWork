package labJ110;
import java.util.InputMismatchException;
import labJ110.part1.Country;
import labJ110.part2.Publisher;

public class ExceptionHandler {
	public void ifIllegalState(double num) throws IllegalStateException {
		if (num <= 0) {
			throw new IllegalStateException(" ");
		}
	}

	public void ifIllegalArgumentException(double num) throws IllegalArgumentException {
		if (num <= 0) {
			throw new IllegalArgumentException(" ");
		}
	}

	public void ifIllegalArgumentException(long num) throws IllegalArgumentException {
		if (num < 0) {
			throw new IllegalArgumentException(" ");
		}
	}

	public void ifIllegalArgumentException(String name) throws IllegalArgumentException {
		if (name.equals(null) || name.trim().isEmpty()) {
			throw new IllegalArgumentException(" ");
		}
	}
	public void ifIllegalArgumentException(Publisher pub) throws IllegalArgumentException {
		if (pub == null) {
			throw new IllegalArgumentException(" ");
		}
	}
	public void ifIllegalArgumentException(int num) throws IllegalArgumentException {
		if (num <= 0) {
			throw new IllegalArgumentException(" ");
		}
	}
}
