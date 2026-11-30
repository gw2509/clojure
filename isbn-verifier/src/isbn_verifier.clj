(ns isbn-verifier
  (:require [clojure.string :as str]))

(def ->numbers (zipmap (seq "0123456789X") (range 11)))

(defn- valid? [coll]
  (let [x-pos (.indexOf coll 10)]
    (and (= 10 (count coll))
         (not (some nil? coll))
         (or (= x-pos 9) (= x-pos -1))
         (zero? (mod (reduce + (map * coll (range 10 0 -1))) 11)))))

(defn isbn?
  "Returns true if the given isbn is valid;
  otherwise, it returns false."
  [isbn]
  (->> (str/replace isbn "-" "")
       (map ->numbers)
       valid?))

; improved solution - 10 lines
(defn isbn? [isbn]
  (->>
    (str/replace isbn "-" "")
    (re-matches #"^\d{9}[\dX]$")
    (map #(if (= % \X) 10 (Character/digit % 10)))
    (map * (range 10 0 -1))
    (apply +)
    (#(and (not= % 0) (= (mod % 11) 0)))))
