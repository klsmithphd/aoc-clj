(ns aoc-clj.year-2026.day02-test
  (:require [clojure.test :refer [deftest testing is]]
            [aoc-clj.util.interface :as u]
            [aoc-clj.year-2026.day02 :as d02]))

(def d02-s01-raw
  ["obbvb"])

(def d02-s01 "obbvb")
(def d02-s02 "roygbv")
(def d02-s03 "vbgyor")
(def d02-s04 "vvvvvv")

(def d02-s05 "rybryb")
(def d02-s06 "vrvbvg")
(def d02-s07 "groovyyoyo")
(def d02-s08 "roygbvroygbvroygbv")

(def d02-s01-moves [[\r \o]
                    [\o \b]
                    [\b \b]
                    [\b \v]
                    [\v \b]])

(deftest parse-test
  (testing "Correctly parses the input"
    (is (= d02-s01 (d02/parse d02-s01-raw)))))

(deftest position-pairs-test
  (testing "Computes the pairwise moves"
    (is (= d02-s01-moves (d02/position-pairs d02-s01)))))

(deftest move-distance-test
  (testing "Computes the distances between each pair of positions"
    (is (= [1 3 6 1 5] (map d02/move-distance d02-s01-moves)))))

(deftest program-distance-test
  (testing "Computes the distance the robot moves for a given program"
    (is (= 16 (d02/program-distance d02-s01)))
    (is (= 11 (d02/program-distance d02-s02)))
    (is (= 30 (d02/program-distance d02-s03)))
    (is (= 35 (d02/program-distance d02-s04)))))

(deftest longest-moves-test
  (testing "Returns the sequence of longest moves by rearranging the program"
    (is (= [\r \r \r \b \b \y \y] (d02/longest-moves d02-s05)))
    (is (= [\r \r \v \v \v \b \g] (d02/longest-moves d02-s06)))))

(deftest longest-moves-distance-test
  (testing "Computes the maximum distance achievable via a program by rearranging moves"
    (is (= 32 (d02/longest-moves-distance d02-s05)))
    (is (= 33 (d02/longest-moves-distance d02-s06)))
    (is (= 55 (d02/longest-moves-distance d02-s07)))
    (is (= 103 (d02/longest-moves-distance d02-s08)))))

(def day02-input (u/parse-puzzle-input d02/parse 2026 2))

(deftest part1-test
  (testing "Reproduces the answer for day02, part1"
    (is (= 3544 (d02/part1 day02-input)))))

(deftest part2-test
  (testing "Reproduces the answer for day02, part2"
    (is (= 5683 (d02/part2 day02-input)))))
