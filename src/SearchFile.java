import java.io.File;
import java.util.List;

public class SearchFile {
    /**
     * Searches for a list of given files in the given directory and its subdirectories recursively.
     * Prints the path(s) to any files found, or a message if none exist.
     *
     * @param directory
     *      directory object to search from
     * @param fileNames
     *      list of file names to search for
     * @param path
     *      recursive param, path so far to this call, display if file found here
     * @param caseSensitive
     *      whether the search should be case-sensitive
     * @return total number of matches found across all files
     */
    public static int search(File directory, List<String> fileNames, String path, boolean caseSensitive) {
        int count = 0;

        File[] children = directory.listFiles();
        if (children == null)
            return 0;

        for (File child : children) {
            if (child.isDirectory()) {
                count += search(child, fileNames, path + File.separator + child.getName(), caseSensitive);
            } else {
                String currentName = child.getName();

                for (String fileName : fileNames) {
                    boolean match;
                    if (caseSensitive)
                        match = currentName.equals(fileName);
                    else
                        match = currentName.equalsIgnoreCase(fileName);

                    if (match) {
                        System.out.println(path + File.separator + currentName);
                        count++;
                        break; // same name file cannot exist in this directory again
                    }
                }
            }
        }
        return count;
    }

    public static void main(String[] args) {
        if (args.length < 3) {
            System.out.println("Please enter atleast 3 arguments: <directory> <caseSensitive:true/false> <file1> [file2 file3 ...]");
            return;
        }

        File startDir = new File(args[0]);
        boolean caseSensitive = Boolean.parseBoolean(args[1]);

        if (!startDir.exists() || !startDir.isDirectory()) {
            System.out.println("Invalid directory: " + startDir.getAbsolutePath());
            return;
        }

        List<String> fileNames = java.util.Arrays.asList(args).subList(2, args.length);

        int totalCount = search(startDir, fileNames, startDir.getAbsolutePath(), caseSensitive);

        if (totalCount == 0)
            System.out.println("No files found.");
        else
            System.out.printf("Files found %d times.", totalCount);
    }
}
