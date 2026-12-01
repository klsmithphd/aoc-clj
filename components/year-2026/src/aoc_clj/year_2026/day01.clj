(ns aoc-clj.year-2026.day01
  "Solution to https://adventofcode.com/2026/day/1")

;; Input parsing
(defn parse
  [input]
  (map read-string input))

;; Puzzle logic
(defn n-extreme-freqs
  "Returns the `n`-(most/least) frequently occurring items from `coll`, where
   the `extremum` argument is either `:most` or `:least`"
  [coll n extremum]
  (let [com (case extremum
              :least <
              :most  >)]
    (->> coll
         frequencies
         (sort-by val com)
         (take n)
         (map first))))

(defn product
  "Returns the product of all the items in `coll`"
  [coll]
  (reduce * coll))

;; Puzzle solutions
(defn part1
  "What do you get if you multiply together the three IDs which appear most often?"
  [ids]
  (product (n-extreme-freqs ids 3 :most)))

(defn part2
  "What do you get if you multiply together the three IDs which appear least often?"
  [ids]
  (product (n-extreme-freqs ids 3 :least)))
