package pers.mingda.leetcode;

import java.util.List;
import java.util.TreeMap;

public class LC0588DesignInMemoryFileSystem {
}

class LC0588FileSystem {

  private final LC0588FileTrie root;

  public LC0588FileSystem() {
    this.root = new LC0588FileTrie("/");
  }

  public List<String> ls(String path) {
    String normalizedPath = normalize(path);
    if ("/".equals(path)) {
      root.getChildren();
    }
    String[] directories = normalizedPath.split("/");
    return root.ls(directories, 0);
  }

  public void mkdir(String path) {
    String normalizedPath = normalize(path);
    String[] directories = normalizedPath.split("/");
    if (!isPathValid(directories)) {
      // error logging / throw
      return;
    }
    root.addDirectory(directories, 0);
  }

  public void addContentToFile(String filePath, String content) {
    String normalizedFilePath = normalize(filePath);
    String[] directories = normalizedFilePath.split("/");
    root.addContent(directories, 0, content);
  }

  public String readContentFromFile(String filePath) {
    String normalizedFilePath = normalize(filePath);
    String[] directories = normalizedFilePath.split("/");
    return root.readContent(directories, 0);
  }

  private String normalize(String path) {
    if (path == null || path.isEmpty()) {
      return "";
    }
    if ("/".equals(path.trim())) {
      return "/";
    }
    if (path.charAt(0) == '/') {
      int l = path.length();
      return path.substring(1, l);
    }
    return path;
  }

  private boolean isPathValid(String[] directories) {
    for (String d : directories) {
      if (d == null || d.isEmpty()) {
        return false;
      }
    }
    return true;
  }
}

class LC0588FileTrie {

  private final TreeMap<String, LC0588FileTrie> children;
  private final boolean isFile;
  private final String name;
  private final StringBuilder sb;

  public LC0588FileTrie(String name) {
    this(name, false);
  }

  public LC0588FileTrie(String name, boolean isFile) {
    this.children = new TreeMap<>();
    this.isFile = isFile;
    this.name = name;
    this.sb = isFile ? new StringBuilder() : null;
  }

  public void addDirectory(String[] directories, int index) {
    addDirectory(directories, directories.length, index);
  }

  public List<String> ls(String[] directories, int index) {
    LC0588FileTrie node = getNode(directories, index);
    if (node == null) {
      return List.of();
    } else if (node.getIsFile()) {
      return List.of(node.getName());
    } else {
      return node.getChildren();
    }
  }

  public boolean addContent(String[] directories, int index, String content) {
    int l = directories.length;
    LC0588FileTrie folder = addDirectory(directories, l - 1, index);
    if (folder == null) {
      return false;
    }

    LC0588FileTrie file = folder.addFile(directories[l - 1]);
    if (file == null) {
      return false;
    }
    file.append(content);
    return true;
  }

  public String readContent(String[] directories, int index) {
    LC0588FileTrie file = getNode(directories, index);
    if (file == null || !file.getIsFile()) {
      return "";
    }
    return file.read();
  }

  public LC0588FileTrie addFile(String name) {
    if (children.containsKey(name) && !children.get(name).getIsFile()) {
      return null;
    }
    if (!children.containsKey(name)) {
      children.put(name, new LC0588FileTrie(name, true));
    }
    return children.get(name);
  }

  public void append(String content) {
    if (!getIsFile()) {
      return;
    }
    sb.append(content);
  }

  public String read() {
    if (!getIsFile()) {
      return "";
    }
    return sb.toString();
  }

  public boolean getIsFile() {
    return isFile;
  }

  public String getName() {
    return name;
  }

  public List<String> getChildren() {
    return children.keySet().stream().toList();
  }

  private LC0588FileTrie addDirectory(String[] directories, int limit, int index) {
    if (limit == index) {
      return this;
    }
    String d = directories[index];
    if (!children.containsKey(d)) {
      children.put(d, new LC0588FileTrie(d));
    }

    LC0588FileTrie child = children.get(d);
    if (child.getIsFile()) {
      // error log or throw
      return null;
    }
    return child.addDirectory(directories, limit, index + 1);
  }

  private LC0588FileTrie getNode(String[] directories, int index) {
    int l = directories.length;
    if (index == l) {
      return this;
    }
    String d = directories[index];
    if (!children.containsKey(d) || (index != l - 1 && children.get(d).getIsFile())) {
      return null;
    }
    return children.get(d).getNode(directories, index + 1);
  }
}

/**
 * Your FileSystem object will be instantiated and called as such:
 * FileSystem obj = new FileSystem();
 * List<String> param_1 = obj.ls(path);
 * obj.mkdir(path);
 * obj.addContentToFile(filePath,content);
 * String param_4 = obj.readContentFromFile(filePath);
 */