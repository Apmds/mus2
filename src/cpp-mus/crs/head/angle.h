#ifndef CRS_ANGLE_H
#define CRS_ANGLE_H

#include "string"

class angle {

    private:
        float val; // degrees, range: -180 to 180

    public:

        static float normalize(float angle);
        explicit angle(const float val_) : val(normalize(val_)) {};
        explicit angle(const int val_) : val(normalize(static_cast<float>(val_))) {};
        explicit angle(const double val_) : val(normalize(static_cast<float>(val_))) {};
        explicit angle() : val(0) {};
        angle operator + ( const angle& other) const;
        angle operator - ( const angle& other) const;
        angle operator * ( const angle& other) const;
        angle operator / ( const angle& other) const;

        bool operator == (const angle& other) const;
        bool operator != (const angle& other) const;
        bool operator < (const angle& other) const;
        bool operator > (const angle& other) const;
        bool operator <= (const angle& other) const;
        bool operator >= (const angle& other) const;


        angle& operator=(float other);

        angle operator + ( const float other) const;
        angle operator - ( const float other) const;
        angle operator * ( const float other) const;
        angle operator / ( const float other) const;

        static float deg2rad(float deg) {
            return deg * 3.14159265358979323846 / 180.0;
        }
        static float rad2deg(float rad) {
            return rad * 180.0 / 3.14159265358979323846;
        }

        operator float() const {
            return val;
        }

        operator double() const {
            return static_cast<double>(val);
        }

        float getValue() const;
        virtual ~angle() = default;

        [[nodiscard]] std::string toString() const;
};
inline std::ostream& operator<<(std::ostream& os, const angle& b) {
    return os << b.toString();
}
// Non-member operator overloads for multiplication with scalar types
inline float operator*(float scalar, const angle& a) {
    return scalar * a.getValue();
}

inline int operator*(int scalar, const angle& a) {
    return scalar * static_cast<int>(a.getValue());
}
// Non-member operator overloads for multiplication with scalar types
inline float operator/(float scalar, const angle& a) {
    return scalar * a.getValue();
}

inline int operator/(int scalar, const angle& a) {
    return scalar * static_cast<int>(a.getValue());
}
// Non-member operator overloads for multiplication with scalar types
inline float operator+(float scalar, const angle& a) {
    return scalar * a.getValue();
}

inline int operator+(int scalar, const angle& a) {
    return scalar * static_cast<int>(a.getValue());
}
// Non-member operator overloads for multiplication with scalar types
inline float operator-(float scalar, const angle& a) {
    return scalar * a.getValue();
}

inline int operator-(int scalar, const angle& a) {
    return scalar * static_cast<int>(a.getValue());
}


#endif //CRS_ANGLE_H
