package test;

import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import org.junit.platform.suite.api.IncludeClassNamePatterns;
import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectClasses({ test.DAL.MariaDBDAOTestCase.class,  })
@IncludeClassNamePatterns({ "^.*TestCase$" })
@Execution(ExecutionMode.CONCURRENT)
public class ParallelTestSuite {
}
