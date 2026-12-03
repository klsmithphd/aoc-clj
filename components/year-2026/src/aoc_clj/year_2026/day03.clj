(ns aoc-clj.year-2026.day03
  "Solution to https://adventofcode.com/2026/day/3"
  (:require [clojure.math.combinatorics :as combo]
            [clojure.set :as set]))

;; Input parsing
(defn parse-line
  [line-idx line]
  (let [trees (->> (map-indexed (fn [idx itm] [idx (= \# itm)]) line)
                   (filter second)
                   (map first)
                   set)]
    [line-idx trees]))

(defn parse
  [input]
  (->> (map-indexed parse-line input)
       (into {})))

;; Puzzle logic


;; Seems like it'd be useful to construct an index of the trees, e.g., by row:

;; #...#
;; .....
;; .....
;; .....
;; #...#


;; for each tree position, check to see if you can form a square with all the trees to its right
;; and then down
;; (only right to avoid double-counting)


;; For each row index, look at all the pairwise combinations of column indices.
;; For row i, cols j and k, a square requires row i+(k-j) to also have trees at cols j and k.
(defn square?
  [trees this-row [col-a col-b]]
  (let [lower-row (+ this-row (- col-b col-a))]
    (set/subset? #{col-a col-b} (trees lower-row))))

(defn squares-in-this-row
  [trees [this-row row]]
  (->> (combo/combinations row 2)
       (map sort)
       (filter #(square? trees this-row %))
       count))

(defn squares
  [trees]
  (->> (for [i (range (dec (count trees)))]
         (squares-in-this-row trees [i (trees i)]))
       (reduce +)))

;; Puzzle solutions
(defn part1
  [trees]
  (squares trees))

(defn part2
  [_]
  :not-implemented)
