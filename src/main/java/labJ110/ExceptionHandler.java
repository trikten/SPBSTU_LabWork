package labJ110;
import java.util.InputMismatchException;
import labJ110.part1.Country;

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
		if (name == null || name.trim().isEmpty()) {
			throw new IllegalArgumentException(" ");
		}
	}
}
