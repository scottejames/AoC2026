package com.scottejames.aoc2026.util;

import java.util.*;

public class Grid <T>{
    private HashMap<Point, T> _data = new HashMap<>();
    private int width = 0;
    private int height = 0;

    public  Grid() {
    }

    public  Grid(int w, int h){
        width = w -1;
        height = h -1;
    }

    public void Grid(Grid g){
        _data = new HashMap<>(g._data);
        width = g.width;
        height = g.height;
    }

    public void add(Point p, T value) {
        if (p.x > width) width = p.x;
        if (p.y > height) height = p.y;
        _data.put(p, value);
    }
    public void boundedAdd(Point p, T value){
        if (withinGrid(p)){
            add(p,value);
        };
    }
    public T get(Point p) {
        if (_data.get(p) == null) {
            return null;
        }
        return _data.get(p);
    }

    public T getOrDefault(Point p,T d) {
        if (_data.get(p) == null) {
            return d;
        }
        return _data.get(p);
    }

    public List<Point> getRowPoints(int row) {
        List<Point> result = new ArrayList<>();

        for (int i = 0; i <= width; i++) {
            result.add(new Point(i, row));
        }
        return result;
    }

    public List<Point> getColumnPoints(int column) {
        List<Point> result = new ArrayList<>();

        for (int i = 0; i <= height; i++) {
            result.add(new Point(column, i));
        }
        return result;
    }
    public Set<Point> getAllPoints() {
        return _data.keySet();
    }

    public Point locate(T p){
        for (int x = 0; x< width; x++)
            for (int y=0; y< height; y++){
                T value = get(new Point(x,y));
                if (value == p){
                    return new Point(x,y);
                }
            }
        throw new NoSuchElementException("Cant find " + p);
    }

    public List<T> getRow(int r){
        List<T> result = new ArrayList<>();
        List<Point> rowPoints = getRowPoints(r);
        for (Point p : rowPoints){
            result.add(_data.get(p));
        }
        return result;
    }

    public List<T> getColumn(int c){
        List<T> result = new ArrayList<>();
        List<Point> colPoints = getColumnPoints(c);
        for (Point p : colPoints) {
            result.add(_data.get(p));
        }
        return result;
    }

    public List<Point> exists (T e){
        List<Point> result = new ArrayList<>();
        for (Point p: _data.keySet()){
            if (_data.get(p) == e){
                result.add(p);
            }
        }
        return result;
    }

    public void setListOfPoints(List<Point> points, T e){
        for (Point p : points) {
            this.add(p,e);
        }
    }

    public int getWidth() {
        return width;
    }



    public int getHeight() {
        return height;
    }

    public boolean withinGrid(Point p){
        if ((p.x >= 0) && (p.x <=width) &&
                (p.y>=0) &&(p.y <=height))
            return true;
        else
            return false;
    }
    public Set<Point> getNeighbourContaining(Point p,T c){
        Set<Point> result = new HashSet<>();
        Set<Point> neighbours = p.getNeighbours();

        for (Point n : neighbours){
                if (get(n) == c){
                result.add(n);
            }
        }
        return result;

    }
    public Set<Point> getNeighbourNotContaining(Point p,T c){
        Set<Point> result = new HashSet<>();
        Set<Point> neighbours = p.getCartNeighbours();

        for (Point n : neighbours){
            if (get(n) != c){

                result.add(n);

            }
        }
        return result;

    }
    public void showGrid() {

        for (int y = 0; y <= height; y++) {
            for (int x = 0; x <= width; x++) {
                T value = _data.get(new Point(x, y));
                String show;
                if (value == null) show = ".";
                else show = value.toString();
                System.out.print(show + " ");
            }
            System.out.println("");
        }
        System.out.println("\n");

    }
    public void showGrid(int minX, int maxX, int minY, int maxY) {

        for (int y = minY; y <= maxY; y++) {
            for (int x = minX; x <= maxX; x++) {
                T value = _data.get(new Point(x, y));
                String show;
                if (value == null) show = ".";
                else show = value.toString();
                System.out.print(show + " ");
            }
            System.out.println("");
        }
    }
    public List<Point> getAllPointsMatching(T m){
        var result = new ArrayList<Point>();
        for(Point p: getAllPoints()){
            if (get(p) == m){
                result.add(p);
            }
        }
        return result;
    }
    public List<T> getAllData(){
        var results = new ArrayList<T>();
        for (Point key: _data.keySet()){
            results.add(_data.get(key));
        }
        return results;
    }

    private boolean[][] makeGrid() {
        int maxX = width;
        int maxY = height;

        boolean[][] grid = new boolean[maxY + 1][maxX + 1];

        for (Point point : _data.keySet()) {
            int c = point.x;
            int r = point.y;
            grid[r][c] = true;
        }
        return grid;
    }

}

